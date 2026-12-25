package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.util.Collections;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$IcdfRankingMap extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder {
    private static final IcdfNotificationManagerOuterClass$IcdfRankingMap DEFAULT_INSTANCE;
    private static volatile Parser<IcdfNotificationManagerOuterClass$IcdfRankingMap> PARSER = null;
    public static final int RANKINGMAP_FIELD_NUMBER = 1;
    private MapFieldLite<String, Integer> rankingMap_ = MapFieldLite.emptyMapField();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
        @Deprecated
        public Map<String, Integer> getRankingMap() {
            return getRankingMapMap();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
        public int getRankingMapCount() {
            return ((IcdfNotificationManagerOuterClass$IcdfRankingMap) this.instance).getRankingMapMap().size();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
        public Map<String, Integer> getRankingMapMap() {
            return Collections.unmodifiableMap(((IcdfNotificationManagerOuterClass$IcdfRankingMap) this.instance).getRankingMapMap());
        }

        public final void putAllRankingMap(Map map) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfRankingMap) this.instance).getMutableRankingMapMap().putAll(map);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class RankingMapDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT32, 0);
    }

    static {
        IcdfNotificationManagerOuterClass$IcdfRankingMap icdfNotificationManagerOuterClass$IcdfRankingMap = new IcdfNotificationManagerOuterClass$IcdfRankingMap();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$IcdfRankingMap;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$IcdfRankingMap.class, icdfNotificationManagerOuterClass$IcdfRankingMap);
    }

    public static IcdfNotificationManagerOuterClass$IcdfRankingMap getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Integer> getMutableRankingMapMap() {
        if (!this.rankingMap_.isMutable()) {
            this.rankingMap_ = this.rankingMap_.mutableCopy();
        }
        return this.rankingMap_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$IcdfRankingMap();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"rankingMap_", RankingMapDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$IcdfRankingMap> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$IcdfRankingMap.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
    @Deprecated
    public Map<String, Integer> getRankingMap() {
        return getRankingMapMap();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
    public int getRankingMapCount() {
        return this.rankingMap_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMapOrBuilder
    public Map<String, Integer> getRankingMapMap() {
        return Collections.unmodifiableMap(this.rankingMap_);
    }
}
