package sathish292004.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class JobPost {

    @Id
    private int postId;

    private String postProfile;

    private String postDesc;

    private Integer reqExperience;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "job_post_post_tech_stack",
            joinColumns = @JoinColumn(name = "job_post_post_id")
    )
    @Column(name = "post_tech_stack")
    private List<String> postTechStack = new ArrayList<>();
}