package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FilterNotificationTrackObserver extends AbstractObserver {
    private static final String FILTER_NOTIFICATION_TRACK = "filter_notification_track";
    private static final String TAG = "FilterNotificationTrackObserver";
    public boolean mFilterNotificationTrackStatus;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new FilterNotificationTrackObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FilterNotificationTrackObserver getInstance() {
            return (FilterNotificationTrackObserver) FilterNotificationTrackObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return FILTER_NOTIFICATION_TRACK;
    }

    public boolean getMFilterNotificationTrackStatus() {
        return this.mFilterNotificationTrackStatus;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context == null) {
            return;
        }
        int i = Settings.Global.getInt(context.getContentResolver(), FILTER_NOTIFICATION_TRACK, 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "filter_notification_track change: ", "FilterNotificationTrackObserver-->", "SystemUi--Notification");
        }
        setMFilterNotificationTrackStatus(i == 0);
    }

    public void setMFilterNotificationTrackStatus(boolean z) {
        this.mFilterNotificationTrackStatus = z;
    }
}
