package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {

    @Id
    @GeneratedValue(strategy =
            GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    @OneToMany(
            mappedBy="article",
            cascade=CascadeType.ALL
    )
    private List<Comment> comments;
}
