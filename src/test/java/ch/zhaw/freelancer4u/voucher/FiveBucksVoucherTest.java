package ch.zhaw.freelancer4u.voucher;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ch.zhaw.freelancer4u.model.Job;
import ch.zhaw.freelancer4u.model.JobType;
import ch.zhaw.freelancer4u.model.voucher.FiveBucksVoucher;

public class FiveBucksVoucherTest {

    @Test
    public void testEmpty() {
        FiveBucksVoucher voucher = new FiveBucksVoucher();
        List<Job> jobs = new ArrayList<>();

        double discount = voucher.getDiscount(jobs);

        assertEquals(0.0, discount);
    }

    @Test
    public void testTen() {
        FiveBucksVoucher voucher = new FiveBucksVoucher();
        List<Job> jobs = new ArrayList<>();

        Job job = new Job();
        job.setTitle("Test Job");
        job.setDescription("Description");
        job.setEarnings(10.0);
        job.setJobType(JobType.IMPLEMENT);
        job.setCompanyId("");

        jobs.add(job);

        double discount = voucher.getDiscount(jobs);

        assertEquals(5.0, discount);
    }
}