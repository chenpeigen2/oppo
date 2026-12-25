package com.oplus.systemui.qs.tiles;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusInnerFakeTile implements QSTile, Dumpable {
    public static final Companion Companion = new Companion();
    public static final String SPEC_BRIGHTNESS_VOLUME = "innerFake_brightness_volume";
    public static final String SPEC_DEVICE = "innerFake_device";
    public static final String SPEC_MEDIA = "innerFake_media";
    private final String tileSpec;
    private QSTile.BooleanState state = new QSTile.BooleanState();
    public final InstanceId instanceId = new InstanceIdSequence(100000).newInstanceId();
    private final OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState = (OplusSeparateNotificationAndQSState) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSState.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusInnerFakeTile(String str, boolean z) {
        this.tileSpec = str;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void addCallback(QSTile.Callback callback) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void click(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void destroy() {
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusInnerFakeTile:");
        printWriter.print("    " + this.tileSpec);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public int getCurrentTileUser() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public InstanceId getInstanceId() {
        return this.instanceId;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.State getState() {
        return this.state;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return "";
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return ((Boolean) this.oplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isDestroyed() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isListening() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void longClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void preloadForSecondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void refreshState() {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void releasePreloadedForSecondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void removeCallback(QSTile.Callback callback) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallbacks() {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void secondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setDetailListening(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setListening(Object obj, boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setTileSpec(String str) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void userSwitch(int i) {
    }
}
