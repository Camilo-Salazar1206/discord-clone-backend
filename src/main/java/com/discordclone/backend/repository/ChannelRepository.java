package com.discordclone.backend.repository;

import com.discordclone.backend.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChannelRepository extends JpaRepository<Channel, Long> {

    List<Channel> findByServerIdOrderByCreatedAtAsc(Long serverId);
}
