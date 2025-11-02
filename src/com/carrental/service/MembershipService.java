package com.carrental.service;

import com.carrental.Member;
import com.carrental.MemberRegistry;
import com.carrental.PricePolicy;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class MembershipService {
    MemberRegistry mRegistry = new MemberRegistry();
    Member member = new Member();
    public MemberRegistry memberRegistry;


    public void addMember(String name, int level, String history) {

        Member newMember = new Member(name, level, history);
        mRegistry.membersList.add(newMember);
    }

    public void showMembers() {
        System.out.println("Medlemmar:");
        for (Member m : mRegistry.membersList) {
            System.out.println("Id: " + m.getId() + " Namn: " + m.getName() + " Nivå: " + m.getLevel() + " Historik: " + m.getHistory());
        }
    }

    public Member findMemberByName(String name) {
        for (Member m : mRegistry.membersList) {
            if (m.getName().equalsIgnoreCase(name)) { // ignore case
                return m;
            }
        }
        return null;
    }

    public boolean deleteMember2(int id) {
        return mRegistry.membersList.removeIf(m -> m.getId() == id);
    }

    public Optional<Member> findMemberById(int id) {
        return mRegistry.membersList.stream()
                .filter(m -> m.getId() == id)
                .findFirst();
    }

    public boolean updateMember(int id, String name, int level, String history) {
        Optional<Member> opt = findMemberById(id);
        if (opt.isPresent()) {
            Member m = opt.get();
            m.setName(name);
            m.setLevel(level);
            m.setHistory(m.getHistory() + history);
            return true;
        }
        return false;
    }

    public void deleteMember(String name) {
        Member toRemove = null;

        for (Member m : mRegistry.membersList) {
            if (m.getName().equals(name)) {
                toRemove = m;
                break;
            }
        }

        if (toRemove != null) {
            mRegistry.membersList.remove(toRemove);
        }
    }
}
