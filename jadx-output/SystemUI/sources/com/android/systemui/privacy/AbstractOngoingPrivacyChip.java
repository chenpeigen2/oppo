package com.android.systemui.privacy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AbstractOngoingPrivacyChip extends FrameLayout implements BackgroundAnimatableView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy expandable$delegate;

    public AbstractOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setId(R.id.privacy_chip);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388629));
        setClipChildren(true);
        setClipToPadding(true);
        AbstractOngoingPrivacyChip$$ExternalSyntheticLambda0 abstractOngoingPrivacyChip$$ExternalSyntheticLambda0 = new AbstractOngoingPrivacyChip$$ExternalSyntheticLambda0();
        abstractOngoingPrivacyChip$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.expandable$delegate = LazyKt__LazyJVMKt.lazy(abstractOngoingPrivacyChip$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ int getChipWidth() {
        return super.getChipWidth();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getContentView() {
        return super.getContentView();
    }

    public Expandable getExpandable() {
        return (Expandable) this.expandable$delegate.getValue();
    }

    public abstract View getLaunchableContentView();

    public abstract List<PrivacyItem> getPrivacyList();

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    public final void setContentDescriptions(String str) {
        setContentDescription(getContext().getString(R.string.ongoing_privacy_chip_content_multiple_apps, str));
    }

    public abstract void setPrivacyList(List<PrivacyItem> list);

    public AbstractOngoingPrivacyChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public AbstractOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ AbstractOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public AbstractOngoingPrivacyChip(Context context) {
        this(context, null, 0, 14, 0);
    }
}
