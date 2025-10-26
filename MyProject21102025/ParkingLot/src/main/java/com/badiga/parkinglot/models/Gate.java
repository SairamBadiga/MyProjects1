package com.badiga.parkinglot.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Gate extends BaseModel {
    private int gateNum;
    @Enumerated(EnumType.STRING)
    private GateType gate_type;
    @Enumerated(EnumType.STRING)
    private GateStatus gateStatus;


    //Setters and Getters


    public int getGateNum() {
        return gateNum;
    }

    public void setGateNum(int gateNum) {
        this.gateNum = gateNum;
    }

    public GateType getGate_type() {
        return gate_type;
    }

    public void setGate_type(GateType gate_type) {
        this.gate_type = gate_type;
    }

    public GateStatus getGateStatus() {
        return gateStatus;
    }

    public void setGateStatus(GateStatus gateStatus) {
        this.gateStatus = gateStatus;
    }
}
