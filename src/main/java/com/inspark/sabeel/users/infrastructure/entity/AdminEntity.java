package com.inspark.sabeel.users.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
// @NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "admins")
public class AdminEntity extends BaseUserEntity {}
