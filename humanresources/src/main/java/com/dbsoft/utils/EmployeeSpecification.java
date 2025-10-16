package com.dbsoft.utils;

import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import com.dbsoft.model.Employee;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> filter(
            String name,
            String lastname,
            String email,
            String phoneNumber,
            Department department,
            Role role,
            Long userId) {


        return (root, query, criteriaBuilder) -> {
            var predicates = criteriaBuilder.conjunction();

            if (name != null && !name.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")),
                                "%" + name.toLowerCase() + "%"));
            }

            if (lastname != null && !lastname.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")),
                                "%" + lastname.toLowerCase() + "%"));
            }

            if (email != null && !email.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("email")),
                                "%" + email.toLowerCase() + "%"));
            }

            if (phoneNumber != null && !phoneNumber.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("phoneNumber")),
                                "%" + phoneNumber.toLowerCase() + "%"));
            }

            if (department != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("department"), department));
            }

            if (role != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("role"), role));
            }

            return predicates;
        };
    }
}
