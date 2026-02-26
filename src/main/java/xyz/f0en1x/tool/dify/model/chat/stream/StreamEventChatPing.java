package xyz.f0en1x.tool.dify.model.chat.stream;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;


/**
 * StreamEventChatPing
 */
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class StreamEventChatPing extends ChunkChatEvent {

  private static final long serialVersionUID = -8945615811547960946L;

  public StreamEventChatPing() {
    super(EventEnum.PING);
  }

}
