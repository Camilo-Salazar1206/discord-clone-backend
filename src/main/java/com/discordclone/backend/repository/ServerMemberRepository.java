package com.discordclone.backend.repository;

import com.discordclone.backend.entity.ServerMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServerMemberRepository extends JpaRepository<ServerMember, Long> {

    Optional<ServerMember> findByServerIdAndUserId(Long serverId, Long userId);

    List<ServerMember> findByUserId(Long userId);

    List<ServerMember> findByServerId(Long serverId);

    boolean existsByServerIdAndUserId(Long serverId, Long userId);
}
