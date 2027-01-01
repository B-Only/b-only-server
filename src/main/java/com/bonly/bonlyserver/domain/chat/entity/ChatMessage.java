package com.bonly.bonlyserver.domain.chat.entity;

import com.bonly.bonlyserver.domain.chat.enums.MessageType;
import com.bonly.bonlyserver.domain.chat.enums.ShareCardType;
import com.bonly.bonlyserver.domain.group.entity.Group;
import com.bonly.bonlyserver.domain.moment.entity.Moment;
import com.bonly.bonlyserver.domain.place.entity.Place;
import com.bonly.bonlyserver.domain.plan.entity.Plan;
import com.bonly.bonlyserver.domain.user.entity.User;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(
        name = "chat_message",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_chat_message_client",
                columnNames = {"sender_id", "client_message_id"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChatMessage extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    private User sender;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 30)
    private MessageType type;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload")
    private Map<String, Object> payload;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id")
    private Place place;

    @Enumerated(EnumType.STRING)
    @Column(name = "share_card_type", length = 20)
    private ShareCardType shareCardType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moment_id")
    private Moment moment;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "client_message_id", length = 36)
    private String clientMessageId;

    @Builder
    private ChatMessage(Group group, User sender, MessageType type, String content, Map<String, Object> payload,
                        Place place, ShareCardType shareCardType, Plan plan, Moment moment,
                        String clientMessageId) {
        this.group = group;
        this.sender = sender;
        this.type = type;
        this.content = content;
        this.payload = payload;
        this.place = place;
        this.shareCardType = shareCardType;
        this.plan = plan;
        this.moment = moment;
        this.clientMessageId = clientMessageId;
    }
}
