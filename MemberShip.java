package com.codegnan.day18;

class Membership {
    String name, plan;
    double fee;

    Membership(String name, String plan, double fee) throws Exception {
        if (name.isEmpty() || plan.isEmpty()) throw new Exception("Error: Name and Plan cannot be empty");
        if (fee <= 0) throw new Exception("Error: Fee must be positive");

        this.name = name;
        this.plan = plan;
        this.fee = fee;
    }

    void displayMembership() {
        System.out.printf("Member: %s, Plan: %s, Fee: %.2f%n", name, plan, fee);
    }
}



