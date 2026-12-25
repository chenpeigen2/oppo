package com.android.systemui.privacy.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyChipContentDescriptionGenerator;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.privacy.ui.compose.PrivacyChipContainerKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ComposeOngoingPrivacyChip extends AbstractOngoingPrivacyChip {
    private final ComposeView chipComposableView;
    private final PrivacyChipContentDescriptionGenerator contentDescriptionGenerator;
    private final Expandable expandable;
    private final LaunchableFrameLayout launchableView;
    private List<PrivacyItem> privacyList;
    private final MutableState privacyTypes$delegate;
    private final MutableState showPrivacyText$delegate;

    public static Unit $r8$lambda$30bU6gTOqh2rsJ6etlk2l09gdd8(ComposeOngoingPrivacyChip composeOngoingPrivacyChip, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-729505187, i, -1, "com.android.systemui.privacy.ui.view.ComposeOngoingPrivacyChip.chipComposableView.<anonymous>.<anonymous> (ComposeOngoingPrivacyChip.kt:70)");
            }
            PrivacyChipContainerKt.PrivacyChipContainer(composeOngoingPrivacyChip.getPrivacyTypes(), composeOngoingPrivacyChip.getShowPrivacyText(), null, false, composeOngoingPrivacyChip.getExpandable(), composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public ComposeOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.privacyTypes$delegate = SnapshotStateKt.mutableStateOf(SetsKt__SetsKt.emptySet(), SnapshotStateKt.structuralEqualityPolicy());
        this.contentDescriptionGenerator = new PrivacyChipContentDescriptionGenerator(getContext());
        this.expandable = new Expandable();
        this.showPrivacyText$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.privacyList = CollectionsKt__CollectionsKt.emptyList();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        ComposeOngoingPrivacyChip$$ExternalSyntheticLambda0 composeOngoingPrivacyChip$$ExternalSyntheticLambda0 = new ComposeOngoingPrivacyChip$$ExternalSyntheticLambda0();
        composeOngoingPrivacyChip$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-729505187, true, composeOngoingPrivacyChip$$ExternalSyntheticLambda0));
        this.chipComposableView = composeView;
        LaunchableFrameLayout launchableFrameLayout = new LaunchableFrameLayout(context);
        this.launchableView = launchableFrameLayout;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        launchableFrameLayout.addView(composeView);
        addView(launchableFrameLayout, layoutParams);
    }

    private final Set<PrivacyType> getPrivacyTypes() {
        return (Set) this.privacyTypes$delegate.getValue();
    }

    private final void setPrivacyTypes(Set<? extends PrivacyType> set) {
        this.privacyTypes$delegate.setValue(set);
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ int getChipWidth() {
        return super.getChipWidth();
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getContentView() {
        return super.getContentView();
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public Expandable getExpandable() {
        return this.expandable;
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public View getLaunchableContentView() {
        return this.launchableView;
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public List<PrivacyItem> getPrivacyList() {
        return this.privacyList;
    }

    public final boolean getShowPrivacyText() {
        return ((Boolean) this.showPrivacyText$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip, com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        getLaunchableContentView().setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }

    @Override // com.android.systemui.privacy.AbstractOngoingPrivacyChip
    public void setPrivacyList(List<PrivacyItem> list) {
        if (Intrinsics.areEqual(list, this.privacyList)) {
            return;
        }
        List<PrivacyItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrivacyItem) it.next()).getPrivacyType());
        }
        Set<? extends PrivacyType> set = CollectionsKt___CollectionsKt.toSet(arrayList);
        setContentDescriptions(this.contentDescriptionGenerator.joinTypesForContentDescription(set));
        setPrivacyTypes(set);
        this.privacyList = list;
    }

    public final void setShowPrivacyText(boolean z) {
        this.showPrivacyText$delegate.setValue(Boolean.valueOf(z));
    }

    public ComposeOngoingPrivacyChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public ComposeOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ ComposeOngoingPrivacyChip(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public ComposeOngoingPrivacyChip(Context context) {
        this(context, null, 0, 14, 0);
    }
}
