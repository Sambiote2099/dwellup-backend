package net.dwellup.realtor.service;

public interface SignupService {
    void registerUserWithNid(Long nidValue, String name, String password, String userType);
}
