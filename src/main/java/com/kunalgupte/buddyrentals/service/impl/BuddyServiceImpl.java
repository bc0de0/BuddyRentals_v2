package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.BuddyDto;
import com.kunalgupte.buddyrentals.service.BuddyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuddyServiceImpl implements BuddyService {
    @Override
    public List<BuddyDto> getAllBuddies() {
        return List.of();
    }

    @Override
    public BuddyDto getBuddyById(Long id) {
        return null;
    }

    @Override
    public BuddyDto updateBuddy(Long buddyId, BuddyDto profile) {
        return null;
    }
}
