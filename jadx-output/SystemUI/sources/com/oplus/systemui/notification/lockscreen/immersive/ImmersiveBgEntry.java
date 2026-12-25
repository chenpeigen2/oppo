package com.oplus.systemui.notification.lockscreen.immersive;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.seedling.ImmersiveViewEntry;
import com.oplus.systemui.notification.lockscreen.seedling.LockScreenSeedingInteractor;
import com.oplus.systemui.notification.lockscreen.seedling.SeedlingImmersiveViewState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImmersiveBgEntry extends ImmersiveViewEntry {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImmersiveBgEntry";
    public final int cardType;
    private final CustomRowEntry entry;
    private Rect sendBounds;
    private final ExpandableView stackView;
    private final View view;
    private final SeedlingImmersiveViewState viewState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ImmersiveBgEntry(View view, CustomRowEntry customRowEntry, SeedlingImmersiveViewState seedlingImmersiveViewState, ExpandableView expandableView, Rect rect) {
        super(customRowEntry, seedlingImmersiveViewState);
        this.view = view;
        this.entry = customRowEntry;
        this.viewState = seedlingImmersiveViewState;
        this.stackView = expandableView;
        this.sendBounds = rect;
        this.cardType = LockScreenSeedingInteractor.Companion.getBgType(getEntry());
    }

    @Override // com.oplus.systemui.notification.lockscreen.seedling.ImmersiveViewEntry
    public CustomRowEntry getEntry() {
        return this.entry;
    }

    public final Rect getSendBounds() {
        return this.sendBounds;
    }

    public final ExpandableView getStackView() {
        return this.stackView;
    }

    public final View getView() {
        return this.view;
    }

    @Override // com.oplus.systemui.notification.lockscreen.seedling.ImmersiveViewEntry
    public SeedlingImmersiveViewState getViewState() {
        return this.viewState;
    }

    public final boolean isViewSurfaceType() {
        int i = this.cardType;
        return i == -1 || i == 1;
    }

    public final void setSendBounds(Rect rect) {
        this.sendBounds = rect;
    }
}
