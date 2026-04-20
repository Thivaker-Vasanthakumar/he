package ch.zhaw.freelancer4u.model.voucher;

import java.util.List;

import ch.zhaw.freelancer4u.model.Job;
import ch.zhaw.freelancer4u.model.JobType;

public class TwoForOneVoucher implements Voucher {

    private JobType jobType;

    public TwoForOneVoucher(JobType jobType) {
        this.jobType = jobType;
    }

    @Override
    public double getDiscount(List<Job> jobs) {
        if (jobs == null || jobs.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
        int count = 0;

        for (Job job : jobs) {
            if (job.getJobType() == jobType) {
                total += job.getEarnings();
                count++;
            }
        }

        if (count < 2) {
            return 0.0;
        }

        return total / 2.0;
    }
}