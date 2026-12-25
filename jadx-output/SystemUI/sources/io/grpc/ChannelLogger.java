package io.grpc;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ChannelLogger {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChannelLogLevel {
        public static final /* synthetic */ ChannelLogLevel[] $VALUES;
        public static final ChannelLogLevel DEBUG;
        public static final ChannelLogLevel ERROR;
        public static final ChannelLogLevel INFO;
        public static final ChannelLogLevel WARNING;

        static {
            ChannelLogLevel channelLogLevel = new ChannelLogLevel("DEBUG", 0);
            DEBUG = channelLogLevel;
            ChannelLogLevel channelLogLevel2 = new ChannelLogLevel("INFO", 1);
            INFO = channelLogLevel2;
            ChannelLogLevel channelLogLevel3 = new ChannelLogLevel("WARNING", 2);
            WARNING = channelLogLevel3;
            ChannelLogLevel channelLogLevel4 = new ChannelLogLevel("ERROR", 3);
            ERROR = channelLogLevel4;
            $VALUES = new ChannelLogLevel[]{channelLogLevel, channelLogLevel2, channelLogLevel3, channelLogLevel4};
        }

        public static ChannelLogLevel valueOf(String str) {
            return (ChannelLogLevel) Enum.valueOf(ChannelLogLevel.class, str);
        }

        public static ChannelLogLevel[] values() {
            return (ChannelLogLevel[]) $VALUES.clone();
        }
    }

    public abstract void log(ChannelLogLevel channelLogLevel, String str);

    public abstract void log(ChannelLogLevel channelLogLevel, String str, Object... objArr);
}
