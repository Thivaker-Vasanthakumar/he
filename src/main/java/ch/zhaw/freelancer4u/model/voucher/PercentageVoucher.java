package ch.zhaw.freelancer4u.model.voucher;

import java.util.List;
import ch.zhaw.freelancer4u.model.Job;

public class PercentageVoucher implements Voucher {

    private int discount;

    public PercentageVoucher(int discount) {
        if (discount > 50) {
            throw new RuntimeException("Error: Discount value must less or equal 50.");
        }
        if (discount <= 0) {
            throw new RuntimeException("Error: Discount value must be greater zero.");
        }
        this.discount = discount;
    }

    @Override
    public double getDiscount(List<Job> jobs) {
        if (jobs == null || jobs.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;

        for (Job job : jobs) {
            total += job.getEarnings();
        }

        return total * discount / 100.0;
    }
}