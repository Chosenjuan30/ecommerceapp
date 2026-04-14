
package com.dreamcommerce.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class User {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String email;
 private String password;

 @Enumerated(EnumType.STRING)
 private Role role;
}
