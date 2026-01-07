package com._Angel.UnityBE.Features.Events.Entities;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com._Angel.UnityBE.Features.Address.AddressEntity;
import com._Angel.UnityBE.Features.EventsTags.EventsTagsEntity;
import com._Angel.UnityBE.Features.EventsTypes.EventTypeEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity(name = "events")
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(length = 100)
    private String webUrl;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "eventEntity")
    private AddressEntity addressEntity;

    @Builder.Default
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "event_type_fk", joinColumns = @JoinColumn(name = "event_id", referencedColumnName = "id"), inverseJoinColumns = @JoinColumn(name = "event_type", referencedColumnName = "id"))
    private Set<EventTypeEntity> eventTypeEntities = new HashSet<>();

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "events_tags", joinColumns = @JoinColumn(name = "event_id", referencedColumnName = "id"), inverseJoinColumns = @JoinColumn(name = "event_tags", referencedColumnName = "id")

    )
    private List<EventsTagsEntity> eventsTagsEntities;

    @CreationTimestamp
    private Date CreatedDate;

    @UpdateTimestamp
    private Date UpdatedDate;

}
