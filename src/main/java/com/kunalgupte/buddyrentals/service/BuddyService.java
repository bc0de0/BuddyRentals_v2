package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.BuddyDto;

import java.util.List;

public interface BuddyService {

    List<BuddyDto> getAllBuddies();

    BuddyDto getBuddyById(Long id);

    BuddyDto updateBuddy(Long buddyId, BuddyDto profile);
}

