package ru.naboyshchikovfp.tour_agency.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import ru.naboyshchikovfp.tour_agency.models.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Long> {
    Optional<UserModel> findByEmail(String email);

    // Сериализует создание бронирований одного пользователя до завершения транзакции.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from UserModel u where u.email = :email")
    Optional<UserModel> findByEmailForUpdate(@Param("email") String email);

    boolean existsByEmail(String email);
    
}
