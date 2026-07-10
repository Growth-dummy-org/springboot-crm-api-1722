package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class CrmStats {

    private CrmStats() {
    }

    public static int count(List<Crm> items) {
        return items == null ? 0 : items.size();
    }
}
