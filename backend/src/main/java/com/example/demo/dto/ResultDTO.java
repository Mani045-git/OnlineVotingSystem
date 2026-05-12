package com.example.demo.dto;

public class ResultDTO {

    private String name;
    private String party;
    private Long voteCount;

    public ResultDTO(String name, String party, Long voteCount) {
        this.name = name;
        this.party = party;
        this.voteCount = voteCount;
    }

    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public Long getVoteCount() {
        return voteCount;
    }
}