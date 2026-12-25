package com.oplus.systemui.aod.aodclock.helper;

import android.media.MediaMetadata;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class NotificationMediaHelper {
    private final NotificationMediaManager mMediaManager;
    private final OplusMediaDataManagerEx mediaDataManagerEx;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Singleton {
        public static final /* synthetic */ Singleton[] $VALUES;
        public static final Singleton INSTANCE;
        private NotificationMediaHelper singleton;

        /* JADX INFO: Fake field, exist only in values array */
        Singleton EF0;

        static {
            Singleton singleton = new Singleton("INSTANCE", 0);
            singleton.singleton = new NotificationMediaHelper(0);
            INSTANCE = singleton;
            $VALUES = new Singleton[]{singleton};
        }

        public static Singleton valueOf(String str) {
            return (Singleton) Enum.valueOf(Singleton.class, str);
        }

        public static Singleton[] values() {
            return (Singleton[]) $VALUES.clone();
        }

        public NotificationMediaHelper getInstance() {
            return this.singleton;
        }
    }

    private NotificationMediaHelper() {
        this.mMediaManager = (NotificationMediaManager) Dependency.sDependency.getDependencyInner(NotificationMediaManager.class);
        this.mediaDataManagerEx = (OplusMediaDataManagerEx) DependencyEx.sDependency.getDependency(OplusMediaDataManagerEx.class);
    }

    public static NotificationMediaHelper getInstance() {
        return Singleton.INSTANCE.getInstance();
    }

    private OplusMediaDataManagerEx getMediaDataManagerEx() {
        return this.mediaDataManagerEx;
    }

    public MediaMetadata getMediaMetadata() {
        return this.mMediaManager.getMediaMetadata();
    }

    public boolean hasMediaSessionNotification() {
        NotificationMediaManager notificationMediaManager = this.mMediaManager;
        return (notificationMediaManager == null || notificationMediaManager.getMediaMetadata() == null) ? false : true;
    }

    public boolean isAodMediaEnable() {
        return this.mMediaManager != null && ((AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class)).isAodMediaEnable();
    }

    public /* synthetic */ NotificationMediaHelper(int i) {
        this();
    }
}
