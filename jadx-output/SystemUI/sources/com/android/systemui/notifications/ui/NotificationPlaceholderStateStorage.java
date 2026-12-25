package com.android.systemui.notifications.ui;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Scale;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.notifications.ui.composable.HeadsUpPlaceholderContentPicker;
import com.android.systemui.notifications.ui.composable.StackPlaceholderContentPicker;
import com.android.systemui.util.state.SynchronouslyObservableStateMap;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationPlaceholderStateStorage implements Dumpable {
    private final SynchronouslyObservableStateMap hunBounds;
    private final HeadsUpPlaceholderContentPicker hunPicker;
    private final SynchronouslyObservableStateMap stackAlpha;
    private final SynchronouslyObservableStateMap stackBounds;
    private final StackPlaceholderContentPicker stackPicker;
    private final SynchronouslyObservableStateMap stackScale;
    private final SynchronouslyObservableStateMap stackScrollTop;

    public static float $r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc(NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, Map map) {
        Float f = (Float) NotificationPlaceholderStateStorageKt.access$pickValueFrom(notificationPlaceholderStateStorage.stackPicker, map);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static YSpace $r8$lambda$UA7X2D9LdtUsdUbbJeiv97qQzwc(NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, Map map) {
        YSpace ySpace = (YSpace) NotificationPlaceholderStateStorageKt.access$pickValueFrom(notificationPlaceholderStateStorage.stackPicker, map);
        return ySpace == null ? YSpace.Companion.getZero() : ySpace;
    }

    public static float $r8$lambda$WkEhyBLZ_BQE5KJ6a6NetSSiUdU(NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, Map map) {
        Float f = (Float) NotificationPlaceholderStateStorageKt.access$pickValueFrom(notificationPlaceholderStateStorage.stackPicker, map);
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public static YSpace $r8$lambda$oesVVQ0Qc9jxWcRzY01K2GEcOww(NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, Map map) {
        YSpace ySpace = (YSpace) NotificationPlaceholderStateStorageKt.access$pickValueFrom(notificationPlaceholderStateStorage.hunPicker, map);
        return ySpace == null ? YSpace.Companion.getZero() : ySpace;
    }

    /* renamed from: $r8$lambda$xs_XK5MqjWMqzns95nIdaxwM-6M, reason: not valid java name */
    public static Scale m6149$r8$lambda$xs_XK5MqjWMqzns95nIdaxwM6M(NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, Map map) {
        Scale scale = (Scale) NotificationPlaceholderStateStorageKt.access$pickValueFrom(notificationPlaceholderStateStorage.stackPicker, map);
        return scale == null ? Scale.Companion.getDefault() : scale;
    }

    public NotificationPlaceholderStateStorage(HeadsUpPlaceholderContentPicker headsUpPlaceholderContentPicker, StackPlaceholderContentPicker stackPlaceholderContentPicker, DumpManager dumpManager) {
        this.hunPicker = headsUpPlaceholderContentPicker;
        this.stackPicker = stackPlaceholderContentPicker;
        dumpManager.registerNormalDumpable(this);
        NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 notificationPlaceholderStateStorage$$ExternalSyntheticLambda0 = new NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(0);
        notificationPlaceholderStateStorage$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackScrollTop = new SynchronouslyObservableStateMap(notificationPlaceholderStateStorage$$ExternalSyntheticLambda0);
        NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 notificationPlaceholderStateStorage$$ExternalSyntheticLambda02 = new NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(1);
        notificationPlaceholderStateStorage$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackBounds = new SynchronouslyObservableStateMap(notificationPlaceholderStateStorage$$ExternalSyntheticLambda02);
        NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 notificationPlaceholderStateStorage$$ExternalSyntheticLambda03 = new NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(2);
        notificationPlaceholderStateStorage$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.hunBounds = new SynchronouslyObservableStateMap(notificationPlaceholderStateStorage$$ExternalSyntheticLambda03);
        NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 notificationPlaceholderStateStorage$$ExternalSyntheticLambda04 = new NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(3);
        notificationPlaceholderStateStorage$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackAlpha = new SynchronouslyObservableStateMap(notificationPlaceholderStateStorage$$ExternalSyntheticLambda04);
        NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 notificationPlaceholderStateStorage$$ExternalSyntheticLambda05 = new NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(4);
        notificationPlaceholderStateStorage$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackScale = new SynchronouslyObservableStateMap(notificationPlaceholderStateStorage$$ExternalSyntheticLambda05);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("stackScrollTop: " + this.stackScrollTop);
        printWriter.println("stackBounds: " + this.stackBounds);
        printWriter.println("hunBounds: " + this.hunBounds);
        printWriter.println("stackAlpha: " + this.stackAlpha);
        printWriter.println("stackScale: " + this.stackScale);
    }

    public final SynchronouslyObservableStateMap getHunBounds() {
        return this.hunBounds;
    }

    public final SynchronouslyObservableStateMap getStackAlpha() {
        return this.stackAlpha;
    }

    public final SynchronouslyObservableStateMap getStackBounds() {
        return this.stackBounds;
    }

    public final SynchronouslyObservableStateMap getStackScale() {
        return this.stackScale;
    }

    public final SynchronouslyObservableStateMap getStackScrollTop() {
        return this.stackScrollTop;
    }

    public final void resetHunBounds(ContentKey contentKey) {
        this.hunBounds.remove(contentKey);
    }

    public final void resetStackAlpha(ContentKey contentKey) {
        this.stackAlpha.remove(contentKey);
    }

    public final void resetStackBounds(ContentKey contentKey) {
        this.stackBounds.remove(contentKey);
    }

    public final void resetStackScale(ContentKey contentKey) {
        this.stackScale.remove(contentKey);
    }

    public final void resetStackScrollTop(ContentKey contentKey) {
        this.stackScrollTop.remove(contentKey);
    }

    public final void setHunBounds(ContentKey contentKey, YSpace ySpace) {
        this.hunBounds.set(contentKey, ySpace);
    }

    public final void setStackAlpha(ContentKey contentKey, Float f) {
        this.stackAlpha.set(contentKey, f);
    }

    public final void setStackBounds(ContentKey contentKey, YSpace ySpace) {
        this.stackBounds.set(contentKey, ySpace);
    }

    public final void setStackScale(ContentKey contentKey, Scale scale) {
        this.stackScale.set(contentKey, scale);
    }

    public final void setStackScrollTop(ContentKey contentKey, float f) {
        this.stackScrollTop.set(contentKey, Float.valueOf(f));
    }
}
