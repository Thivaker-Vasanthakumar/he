package ch.zhaw.freelancer4u.model;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class JobStateAggregationDTO {

    private String id;
    private String count;
    private List<String> jobIds;

}