package com.faifly.demo.repository.specification;

import com.faifly.demo.models.Patient;
import com.faifly.demo.models.Visit;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class PatientSpecifications {
    public static Specification<Patient> withFilters(String search, List<Long> doctorIds) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.isFalse(root.get("isDeleted")));

            if (search != null && !search.isBlank()) {
                String[] searchTerms = search.trim().toLowerCase().split("\\s+");

                for (String term : searchTerms) {
                    String pattern = "%" + term + "%";
                    predicates.add(cb.or(
                            cb.like(cb.lower(root.get("firstName")), pattern),
                            cb.like(cb.lower(root.get("lastName")), pattern)
                    ));
                }
            }

            if (doctorIds != null && !doctorIds.isEmpty()) {
                assert query != null;
                Subquery<Long> subquery = query.subquery(Long.class);
                Root<Visit> visitRoot = subquery.from(Visit.class);
                subquery.select(visitRoot.get("patient").get("id"))
                        .where(visitRoot.get("doctor").get("id").in(doctorIds));

                predicates.add(root.get("id").in(subquery));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
