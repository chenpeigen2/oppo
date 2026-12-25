package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.oplus.ocs.icdf.grpcchannel.inner.m;
import io.grpc.internal.ServerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InternalChannelz {
    public static final InternalChannelz INSTANCE;
    public ConcurrentMap perServerSockets;
    public ConcurrentNavigableMap rootChannels;
    public ConcurrentNavigableMap servers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChannelStats {
        public List sockets;
        public List subchannels;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public List sockets;
            public List subchannels;

            public Builder setCallsFailed(long j) {
                return this;
            }

            public Builder setCallsStarted(long j) {
                return this;
            }

            public Builder setCallsSucceeded(long j) {
                return this;
            }

            public Builder setChannelTrace(ChannelTrace channelTrace) {
                return this;
            }

            public Builder setLastCallStartedNanos(long j) {
                return this;
            }

            public Builder setSockets(List<InternalWithLogId> list) {
                Preconditions.checkState(this.subchannels.isEmpty());
                list.getClass();
                this.sockets = Collections.unmodifiableList(list);
                return this;
            }

            public Builder setState(ConnectivityState connectivityState) {
                return this;
            }

            public Builder setSubchannels(List<InternalWithLogId> list) {
                Preconditions.checkState(this.sockets.isEmpty());
                list.getClass();
                this.subchannels = Collections.unmodifiableList(list);
                return this;
            }

            public Builder setTarget(String str) {
                return this;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChannelTrace {
        public List events;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public Long creationTimeNanos;
            public List events;
            public Long numEventsLogged;

            public Builder setCreationTimeNanos(long j) {
                this.creationTimeNanos = Long.valueOf(j);
                return this;
            }

            public Builder setEvents(List<Event> list) {
                this.events = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public Builder setNumEventsLogged(long j) {
                this.numEventsLogged = Long.valueOf(j);
                return this;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Event {
            public InternalWithLogId channelRef;
            public String description;
            public Severity severity;
            public InternalWithLogId subchannelRef;
            public long timestampNanos;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Builder {
                public InternalWithLogId channelRef;
                public String description;
                public Severity severity;
                public InternalWithLogId subchannelRef;
                public Long timestampNanos;

                public final Event build() {
                    this.description.getClass();
                    this.severity.getClass();
                    this.timestampNanos.getClass();
                    Preconditions.checkState(this.channelRef == null || this.subchannelRef == null, "at least one of channelRef and subchannelRef must be null");
                    String str = this.description;
                    Severity severity = this.severity;
                    long jLongValue = this.timestampNanos.longValue();
                    InternalWithLogId internalWithLogId = this.channelRef;
                    InternalWithLogId internalWithLogId2 = this.subchannelRef;
                    Event event = new Event();
                    event.description = str;
                    severity.getClass();
                    event.severity = severity;
                    event.timestampNanos = jLongValue;
                    event.channelRef = internalWithLogId;
                    event.subchannelRef = internalWithLogId2;
                    VarHandle.storeStoreFence();
                    return event;
                }

                public Builder setChannelRef(InternalWithLogId internalWithLogId) {
                    this.channelRef = internalWithLogId;
                    return this;
                }

                public Builder setDescription(String str) {
                    this.description = str;
                    return this;
                }

                public Builder setSeverity(Severity severity) {
                    this.severity = severity;
                    return this;
                }

                public Builder setSubchannelRef(InternalWithLogId internalWithLogId) {
                    this.subchannelRef = internalWithLogId;
                    return this;
                }

                public Builder setTimestampNanos(long j) {
                    this.timestampNanos = Long.valueOf(j);
                    return this;
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Severity {
                public static final /* synthetic */ Severity[] $VALUES;
                public static final Severity CT_ERROR;
                public static final Severity CT_INFO;
                public static final Severity CT_WARNING;

                /* JADX INFO: Fake field, exist only in values array */
                Severity EF0;

                static {
                    Severity severity = new Severity("CT_UNKNOWN", 0);
                    Severity severity2 = new Severity("CT_INFO", 1);
                    CT_INFO = severity2;
                    Severity severity3 = new Severity("CT_WARNING", 2);
                    CT_WARNING = severity3;
                    Severity severity4 = new Severity("CT_ERROR", 3);
                    CT_ERROR = severity4;
                    $VALUES = new Severity[]{severity, severity2, severity3, severity4};
                }

                public static Severity valueOf(String str) {
                    return (Severity) Enum.valueOf(Severity.class, str);
                }

                public static Severity[] values() {
                    return (Severity[]) $VALUES.clone();
                }
            }

            public final boolean equals(Object obj) {
                if (obj instanceof Event) {
                    Event event = (Event) obj;
                    if (Objects.equal(this.description, event.description) && Objects.equal(this.severity, event.severity) && this.timestampNanos == event.timestampNanos && Objects.equal(this.channelRef, event.channelRef) && Objects.equal(this.subchannelRef, event.subchannelRef)) {
                        return true;
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Arrays.hashCode(new Object[]{this.description, this.severity, Long.valueOf(this.timestampNanos), this.channelRef, this.subchannelRef});
            }

            public final String toString() {
                MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
                stringHelper.add(this.description, "description");
                stringHelper.add(this.severity, "severity");
                stringHelper.add(this.timestampNanos, "timestampNanos");
                stringHelper.add(this.channelRef, "channelRef");
                stringHelper.add(this.subchannelRef, "subchannelRef");
                return stringHelper.toString();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServerStats {
        public List listenSockets;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public List listenSockets;

            public Builder setCallsFailed(long j) {
                return this;
            }

            public Builder setCallsStarted(long j) {
                return this;
            }

            public Builder setCallsSucceeded(long j) {
                return this;
            }

            public Builder setLastCallStartedNanos(long j) {
                return this;
            }
        }
    }

    static {
        Logger.getLogger(InternalChannelz.class.getName());
        InternalChannelz internalChannelz = new InternalChannelz();
        internalChannelz.servers = new ConcurrentSkipListMap();
        internalChannelz.rootChannels = new ConcurrentSkipListMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        internalChannelz.perServerSockets = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        INSTANCE = internalChannelz;
    }

    public final void addServer(ServerImpl serverImpl) {
    }

    public final void addServerSocket(ServerImpl serverImpl, m mVar) {
        ((ServerSocketMap) this.perServerSockets.get(Long.valueOf(serverImpl.getLogId().getId()))).put(Long.valueOf(mVar.getLogId().getId()), mVar);
    }

    public final void removeServer(ServerImpl serverImpl) {
    }

    public final void removeServerSocket(InternalInstrumented internalInstrumented, m mVar) {
        ((ServerSocketMap) this.perServerSockets.get(Long.valueOf(internalInstrumented.getLogId().getId()))).remove(Long.valueOf(mVar.getLogId().getId()));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServerSocketMap extends ConcurrentSkipListMap<Long, InternalInstrumented> {
        private static final long serialVersionUID = -7883772124944661414L;

        public /* synthetic */ ServerSocketMap(int i) {
            this();
        }

        private ServerSocketMap() {
        }
    }
}
