package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class NameResolver {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Args {
        public ChannelLogger channelLogger;
        public int defaultPort;
        public Executor executor;
        public String overrideAuthority;
        public ProxyDetector proxyDetector;
        public ScheduledExecutorService scheduledExecutorService;
        public ServiceConfigParser serviceConfigParser;
        public SynchronizationContext syncContext;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public ChannelLogger channelLogger;
            public Integer defaultPort;
            public Executor executor;
            public String overrideAuthority;
            public ProxyDetector proxyDetector;
            public ScheduledExecutorService scheduledExecutorService;
            public ServiceConfigParser serviceConfigParser;
            public SynchronizationContext syncContext;

            public Builder setChannelLogger(ChannelLogger channelLogger) {
                channelLogger.getClass();
                this.channelLogger = channelLogger;
                return this;
            }

            public Builder setDefaultPort(int i) {
                this.defaultPort = Integer.valueOf(i);
                return this;
            }

            public Builder setOffloadExecutor(Executor executor) {
                this.executor = executor;
                return this;
            }

            public Builder setOverrideAuthority(String str) {
                this.overrideAuthority = str;
                return this;
            }

            public Builder setProxyDetector(ProxyDetector proxyDetector) {
                proxyDetector.getClass();
                this.proxyDetector = proxyDetector;
                return this;
            }

            public Builder setScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
                scheduledExecutorService.getClass();
                this.scheduledExecutorService = scheduledExecutorService;
                return this;
            }

            public Builder setServiceConfigParser(ServiceConfigParser serviceConfigParser) {
                serviceConfigParser.getClass();
                this.serviceConfigParser = serviceConfigParser;
                return this;
            }

            public Builder setSynchronizationContext(SynchronizationContext synchronizationContext) {
                synchronizationContext.getClass();
                this.syncContext = synchronizationContext;
                return this;
            }
        }

        public ChannelLogger getChannelLogger() {
            ChannelLogger channelLogger = this.channelLogger;
            if (channelLogger != null) {
                return channelLogger;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("ChannelLogger is not set in Builder");
            return null;
        }

        public int getDefaultPort() {
            return this.defaultPort;
        }

        public Executor getOffloadExecutor() {
            return this.executor;
        }

        public String getOverrideAuthority() {
            return this.overrideAuthority;
        }

        public ProxyDetector getProxyDetector() {
            return this.proxyDetector;
        }

        public ScheduledExecutorService getScheduledExecutorService() {
            ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
            if (scheduledExecutorService != null) {
                return scheduledExecutorService;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("ScheduledExecutorService not set in Builder");
            return null;
        }

        public ServiceConfigParser getServiceConfigParser() {
            return this.serviceConfigParser;
        }

        public SynchronizationContext getSynchronizationContext() {
            return this.syncContext;
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.defaultPort, "defaultPort");
            stringHelper.add(this.proxyDetector, "proxyDetector");
            stringHelper.add(this.syncContext, "syncContext");
            stringHelper.add(this.serviceConfigParser, "serviceConfigParser");
            stringHelper.add(this.scheduledExecutorService, "scheduledExecutorService");
            stringHelper.add(this.channelLogger, "channelLogger");
            stringHelper.add(this.executor, "executor");
            stringHelper.add(this.overrideAuthority, "overrideAuthority");
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConfigOrError {
        public Object config;
        public Status status;

        public static ConfigOrError fromConfig(Object obj) {
            ConfigOrError configOrError = new ConfigOrError();
            configOrError.config = obj;
            configOrError.status = null;
            VarHandle.storeStoreFence();
            return configOrError;
        }

        public static ConfigOrError fromError(Status status) {
            ConfigOrError configOrError = new ConfigOrError();
            configOrError.config = null;
            status.getClass();
            configOrError.status = status;
            Preconditions.checkArgument(status, !status.isOk(), "cannot use OK status: %s");
            return configOrError;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ConfigOrError.class == obj.getClass()) {
                ConfigOrError configOrError = (ConfigOrError) obj;
                if (Objects.equal(this.status, configOrError.status) && Objects.equal(this.config, configOrError.config)) {
                    return true;
                }
            }
            return false;
        }

        public Object getConfig() {
            return this.config;
        }

        public Status getError() {
            return this.status;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.status, this.config});
        }

        public final String toString() {
            Object obj = this.config;
            if (obj != null) {
                MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
                stringHelper.add(obj, FantasyWindowDBConstants.ClientField.CONFIG);
                return stringHelper.toString();
            }
            MoreObjects.ToStringHelper stringHelper2 = MoreObjects.toStringHelper(this);
            stringHelper2.add(this.status, LockScreenStatisticUtil.REPORT_ERROR);
            return stringHelper2.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Factory {
        public abstract String getDefaultScheme();

        public abstract NameResolver newNameResolver(URI uri, Args args);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Listener2 {
        public abstract void onError(Status status);

        public abstract void onResult(ResolutionResult resolutionResult);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResolutionResult {
        public List addresses;
        public Attributes attributes;
        public ConfigOrError serviceConfig;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public List addresses;
            public Attributes attributes;
            public ConfigOrError serviceConfig;

            public final ResolutionResult build() {
                List list = this.addresses;
                Attributes attributes = this.attributes;
                ConfigOrError configOrError = this.serviceConfig;
                ResolutionResult resolutionResult = new ResolutionResult();
                resolutionResult.addresses = Collections.unmodifiableList(new ArrayList(list));
                attributes.getClass();
                resolutionResult.attributes = attributes;
                resolutionResult.serviceConfig = configOrError;
                VarHandle.storeStoreFence();
                return resolutionResult;
            }

            public Builder setAddresses(List<EquivalentAddressGroup> list) {
                this.addresses = list;
                return this;
            }

            public Builder setAttributes(Attributes attributes) {
                this.attributes = attributes;
                return this;
            }

            public Builder setServiceConfig(ConfigOrError configOrError) {
                this.serviceConfig = configOrError;
                return this;
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ResolutionResult)) {
                return false;
            }
            ResolutionResult resolutionResult = (ResolutionResult) obj;
            return Objects.equal(this.addresses, resolutionResult.addresses) && Objects.equal(this.attributes, resolutionResult.attributes) && Objects.equal(this.serviceConfig, resolutionResult.serviceConfig);
        }

        public List<EquivalentAddressGroup> getAddresses() {
            return this.addresses;
        }

        public Attributes getAttributes() {
            return this.attributes;
        }

        public ConfigOrError getServiceConfig() {
            return this.serviceConfig;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.addresses, this.attributes, this.serviceConfig});
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            stringHelper.add(this.addresses, "addresses");
            stringHelper.add(this.attributes, "attributes");
            stringHelper.add(this.serviceConfig, "serviceConfig");
            return stringHelper.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ServiceConfigParser {
        public abstract ConfigOrError parseServiceConfig(Map map);
    }

    public abstract String getServiceAuthority();

    public void refresh() {
    }

    public abstract void shutdown();

    public abstract void start(Listener2 listener2);
}
