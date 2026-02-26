package xyz.f0en1x.tool.dify.model.chat.stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * Base schema for Server-Sent Event chunks in streaming mode.
 */
@AllArgsConstructor
@SuperBuilder
@Data
public class ChunkChatEvent implements Serializable {

  private static final long serialVersionUID = -3757385186286650424L;

  /**
   * The type of event.
   */
  @Getter
  @AllArgsConstructor
  public enum EventEnum {
    MESSAGE("message"),
    AGENT_MESSAGE("agent_message"),
    TTS_MESSAGE("tts_message"),
    TTS_MESSAGE_END("tts_message_end"),
    AGENT_THOUGHT("agent_thought"),
    MESSAGE_FILE("message_file"),
    MESSAGE_END("message_end"),
    MESSAGE_REPLACE("message_replace"),
    ERROR("error"),
    PING("ping");

    @JsonValue
    private final String value;

    @JsonCreator
    public static EventEnum fromValue(String value) {
      for (EventEnum b : EventEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_EVENT = "event";
  @JsonProperty(SERIALIZED_NAME_EVENT)
  @Nonnull
  protected EventEnum event;

  public ChunkChatEvent() {
    this.event = EventEnum.PING;
  }

}

