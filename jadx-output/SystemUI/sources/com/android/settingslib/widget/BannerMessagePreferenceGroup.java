package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewParent;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.widget.preference.banner.R$styleable;
import com.android.systemui.R;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BannerMessagePreferenceGroup extends PreferenceGroup {
    public static final Companion Companion = new Companion();
    private final GroupSection activeSection;
    private Drawable collapseDismissedIcon;
    private String collapseDismissedKey;
    private String collapseDismissedTitle;
    private Drawable collapseIcon;
    private String collapseKey;
    private CharSequence collapseTitle;
    private final GroupSection dismissedSection;
    public int expandContentDescription;
    public int expandDismissedContentDescription;
    private String expandDismissedKey;
    private String expandDismissedTitle;
    private String expandKey;
    private CharSequence expandTitle;
    private final Handler handler;
    public boolean isAnimating;
    private RecyclerView parentRecyclerView;
    public final boolean showDismissedPreferences;
    public int visiblePreferencesWhenCollapsedCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$6c36C3itShIAgo-Oc38u6NZHTkw, reason: not valid java name */
    public static void m5403$r8$lambda$6c36C3itShIAgoOc38u6NZHTkw(BannerMessagePreferenceGroup bannerMessagePreferenceGroup, BannerMessagePreference bannerMessagePreference) {
        Handler handler = bannerMessagePreferenceGroup.handler;
        BannerMessagePreferenceGroup$$ExternalSyntheticLambda4 bannerMessagePreferenceGroup$$ExternalSyntheticLambda4 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda4(1);
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda4.f$0 = bannerMessagePreferenceGroup;
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda4.f$1 = bannerMessagePreference;
        VarHandle.storeStoreFence();
        handler.post(bannerMessagePreferenceGroup$$ExternalSyntheticLambda4);
    }

    public static void $r8$lambda$7aJIRCu29VDAx7wTzRrnyWKv8CI(BannerMessagePreferenceGroup bannerMessagePreferenceGroup, int i) {
        int i2 = 0;
        for (Object obj : bannerMessagePreferenceGroup.dismissedSection.getList()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) obj;
            long j = bannerMessagePreferenceGroup.areAnimationsEnabled() ? i2 : 0L;
            Handler handler = bannerMessagePreferenceGroup.handler;
            BannerMessagePreferenceGroup$$ExternalSyntheticLambda9 bannerMessagePreferenceGroup$$ExternalSyntheticLambda9 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda9();
            bannerMessagePreferenceGroup$$ExternalSyntheticLambda9.f$0 = i2;
            bannerMessagePreferenceGroup$$ExternalSyntheticLambda9.f$1 = i;
            bannerMessagePreferenceGroup$$ExternalSyntheticLambda9.f$2 = bannerMessagePreference;
            bannerMessagePreferenceGroup$$ExternalSyntheticLambda9.f$3 = bannerMessagePreferenceGroup;
            VarHandle.storeStoreFence();
            handler.postDelayed(bannerMessagePreferenceGroup$$ExternalSyntheticLambda9, j);
            i2 = i3;
        }
    }

    public static void $r8$lambda$IsLnFQouvqJyQLmYT5SkexZyWa0(BannerMessagePreferenceGroup bannerMessagePreferenceGroup) {
        bannerMessagePreferenceGroup.dismissedSection.setExpanded(false);
        Iterator<T> it = bannerMessagePreferenceGroup.dismissedSection.getList().iterator();
        while (it.hasNext()) {
            ((BannerMessagePreference) it.next()).setVisible(false);
        }
        NumberButtonPreference expandPref = bannerMessagePreferenceGroup.dismissedSection.getExpandPref();
        if (expandPref != null) {
            expandPref.setOrder(StageCoordinatorExt.MIRAGE_ID_BASE);
        }
    }

    public static void $r8$lambda$jWy0AJrUn929KPAA1N9XLc3laYc(BannerMessagePreferenceGroup bannerMessagePreferenceGroup, int i) {
        bannerMessagePreferenceGroup.activeSection.setExpanded(false);
        int i2 = 0;
        for (Object obj : bannerMessagePreferenceGroup.activeSection.getList()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) obj;
            if (i2 >= i) {
                bannerMessagePreference.setVisible(false);
            }
            i2 = i3;
        }
        bannerMessagePreferenceGroup.isAnimating = false;
    }

    /* renamed from: $r8$lambda$v7RFLtorww_ugq3A8D-gfQfIgAE, reason: not valid java name */
    public static void m5404$r8$lambda$v7RFLtorww_ugq3A8DgfQfIgAE(BannerMessagePreferenceGroup bannerMessagePreferenceGroup, int i, int i2) {
        int i3 = 0;
        for (Object obj : bannerMessagePreferenceGroup.activeSection.getList()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) obj;
            long j = bannerMessagePreferenceGroup.areAnimationsEnabled() ? i3 * 75 : 0L;
            if (i3 >= i) {
                Handler handler = bannerMessagePreferenceGroup.handler;
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda8 bannerMessagePreferenceGroup$$ExternalSyntheticLambda8 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda8();
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda8.f$0 = i3;
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda8.f$1 = i2;
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda8.f$2 = bannerMessagePreference;
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda8.f$3 = bannerMessagePreferenceGroup;
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda8.f$4 = i;
                VarHandle.storeStoreFence();
                handler.postDelayed(bannerMessagePreferenceGroup$$ExternalSyntheticLambda8, j);
            }
            i3 = i4;
        }
    }

    public BannerMessagePreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.activeSection = new GroupSection();
        this.dismissedSection = new GroupSection();
        this.handler = new Handler(Looper.getMainLooper());
        this.visiblePreferencesWhenCollapsedCount = 1;
        setPersistent(false);
        setLayoutResource(R.layout.settingslib_banner_message_preference_group);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BannerMessagePreferenceGroup, i, 0);
        this.expandKey = typedArrayObtainStyledAttributes.getString(8);
        this.expandTitle = typedArrayObtainStyledAttributes.getString(9);
        this.collapseKey = typedArrayObtainStyledAttributes.getString(4);
        this.collapseTitle = typedArrayObtainStyledAttributes.getString(5);
        this.collapseIcon = typedArrayObtainStyledAttributes.getDrawable(3);
        this.showDismissedPreferences = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.expandDismissedKey = typedArrayObtainStyledAttributes.getString(6);
        this.expandDismissedTitle = typedArrayObtainStyledAttributes.getString(7);
        this.collapseDismissedKey = typedArrayObtainStyledAttributes.getString(1);
        this.collapseDismissedTitle = typedArrayObtainStyledAttributes.getString(2);
        this.collapseDismissedIcon = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final int getCollapsiblePreferenceCount() {
        return Math.max(this.activeSection.getList().size() - this.visiblePreferencesWhenCollapsedCount, 0);
    }

    public final void addDismissedPreference(BannerMessagePreference bannerMessagePreference) {
        if (this.showDismissedPreferences) {
            boolean zContains = this.dismissedSection.getList().contains(bannerMessagePreference);
            GroupSection groupSection = this.dismissedSection;
            if (zContains) {
                bannerMessagePreference.setOrder(groupSection.getList().indexOf(bannerMessagePreference) + StageCoordinatorExt.MIRAGE_ID_BASE);
                return;
            }
            int i = 0;
            if (groupSection.getList().size() >= 10) {
                BannerMessagePreference bannerMessagePreference2 = this.dismissedSection.getList().get(0);
                this.dismissedSection.getList().remove(0);
                if (this.dismissedSection.isExpanded) {
                    BannerMessagePreferenceGroup$$ExternalSyntheticLambda4 bannerMessagePreferenceGroup$$ExternalSyntheticLambda4 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda4(i);
                    bannerMessagePreferenceGroup$$ExternalSyntheticLambda4.f$0 = this;
                    bannerMessagePreferenceGroup$$ExternalSyntheticLambda4.f$1 = bannerMessagePreference2;
                    VarHandle.storeStoreFence();
                    bannerMessagePreference2.signalCollapse(false, bannerMessagePreferenceGroup$$ExternalSyntheticLambda4);
                } else {
                    super.removePreference(bannerMessagePreference2);
                }
            }
            this.dismissedSection.getList().add(bannerMessagePreference);
            for (Object obj : this.dismissedSection.getList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ((BannerMessagePreference) obj).setOrder(i + StageCoordinatorExt.MIRAGE_ID_BASE);
                i = i2;
            }
            maybeCreateExpandCollapseDismissedPreference();
            NumberButtonPreference expandPref = this.dismissedSection.getExpandPref();
            if (expandPref != null) {
                expandPref.setCount(this.dismissedSection.getList().size());
            }
            bannerMessagePreference.setVisible(this.dismissedSection.isExpanded);
            if (this.dismissedSection.isExpanded) {
                bannerMessagePreference.signalExpand();
            }
            updateDismissedChildrenVisibility();
        }
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean addPreference(Preference preference) {
        if (!(preference instanceof BannerMessagePreference) || this.activeSection.getList().size() >= 10) {
            return false;
        }
        if (this.activeSection.getList().contains(preference)) {
            return true;
        }
        GroupSection groupSection = this.activeSection;
        boolean z = groupSection.isExpanded || groupSection.getList().size() < this.visiblePreferencesWhenCollapsedCount;
        BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) preference;
        bannerMessagePreference.setVisible(z);
        if (z) {
            bannerMessagePreference.signalExpand();
        }
        boolean zAddPreference = super.addPreference(preference);
        if (zAddPreference) {
            this.activeSection.getList().add(preference);
            maybeCreateExpandCollapsePreference();
            updateCollapsedItemCount();
        }
        return zAddPreference;
    }

    public final boolean areAnimationsEnabled() {
        return Settings.Global.getFloat(getContext().getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) > 0.0f;
    }

    public final int getExpandContentDescription() {
        return this.expandContentDescription;
    }

    public final int getExpandDismissedContentDescription() {
        return this.expandDismissedContentDescription;
    }

    public final RecyclerView getParentRecyclerView(View view) {
        RecyclerView recyclerView = this.parentRecyclerView;
        if (recyclerView != null) {
            recyclerView.getClass();
            if (recyclerView.isAttachedToWindow()) {
                return this.parentRecyclerView;
            }
        }
        for (ViewParent parent = view != null ? view.getParent() : null; parent != null; parent = parent.getParent()) {
            if (parent instanceof RecyclerView) {
                return (RecyclerView) parent;
            }
        }
        return null;
    }

    public final int getVisiblePreferencesWhenCollapsedCount() {
        return this.visiblePreferencesWhenCollapsedCount;
    }

    public final void maybeCreateExpandCollapseDismissedPreference() {
        if (this.dismissedSection.getList().size() > 0) {
            int i = 1;
            if (this.dismissedSection.getExpandPref() == null) {
                GroupSection groupSection = this.dismissedSection;
                NumberButtonPreference numberButtonPreference = new NumberButtonPreference(getContext(), null, 0, 14, 0);
                numberButtonPreference.setKey(this.expandDismissedKey);
                numberButtonPreference.setTitle(this.expandDismissedTitle);
                numberButtonPreference.setCount(this.dismissedSection.getList().size());
                numberButtonPreference.setBtnContentDescription(this.expandDismissedContentDescription);
                numberButtonPreference.setOrder(StageCoordinatorExt.MIRAGE_ID_BASE);
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 bannerMessagePreferenceGroup$$ExternalSyntheticLambda0 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda0(i);
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                numberButtonPreference.setClickListener(bannerMessagePreferenceGroup$$ExternalSyntheticLambda0);
                groupSection.setExpandPref(numberButtonPreference);
                NumberButtonPreference expandPref = this.dismissedSection.getExpandPref();
                expandPref.getClass();
                super.addPreference(expandPref);
            }
            if (this.dismissedSection.getCollapsePref() == null) {
                GroupSection groupSection2 = this.dismissedSection;
                SectionButtonPreference sectionButtonPreference = new SectionButtonPreference(getContext(), null, 0, 14, 0);
                sectionButtonPreference.setKey(this.collapseDismissedKey);
                CharSequence charSequence = this.collapseDismissedTitle;
                if (charSequence == null) {
                    charSequence = this.collapseTitle;
                }
                sectionButtonPreference.setTitle(charSequence);
                Drawable drawable = this.collapseDismissedIcon;
                if (drawable == null) {
                    drawable = this.collapseIcon;
                }
                sectionButtonPreference.setIcon(drawable);
                sectionButtonPreference.setOrder(20000);
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda1 bannerMessagePreferenceGroup$$ExternalSyntheticLambda1 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda1(i);
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                sectionButtonPreference.setOnClickListener(bannerMessagePreferenceGroup$$ExternalSyntheticLambda1);
                groupSection2.setCollapsePref(sectionButtonPreference);
                SectionButtonPreference collapsePref = this.dismissedSection.getCollapsePref();
                collapsePref.getClass();
                super.addPreference(collapsePref);
            }
        }
    }

    public final void maybeCreateExpandCollapsePreference() {
        if (getCollapsiblePreferenceCount() > 0) {
            int i = 0;
            if (this.activeSection.getExpandPref() == null) {
                GroupSection groupSection = this.activeSection;
                NumberButtonPreference numberButtonPreference = new NumberButtonPreference(getContext(), null, 0, 14, 0);
                numberButtonPreference.setKey(this.expandKey);
                numberButtonPreference.setTitle(this.expandTitle);
                numberButtonPreference.setCount(getCollapsiblePreferenceCount());
                numberButtonPreference.setBtnContentDescription(this.expandContentDescription);
                numberButtonPreference.setOrder(1000);
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 bannerMessagePreferenceGroup$$ExternalSyntheticLambda0 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda0(i);
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                numberButtonPreference.setClickListener(bannerMessagePreferenceGroup$$ExternalSyntheticLambda0);
                numberButtonPreference.setVisible(!this.activeSection.isExpanded);
                super.addPreference(numberButtonPreference);
                groupSection.setExpandPref(numberButtonPreference);
            }
            if (this.activeSection.getCollapsePref() == null) {
                GroupSection groupSection2 = this.activeSection;
                SectionButtonPreference sectionButtonPreference = new SectionButtonPreference(getContext(), null, 0, 14, 0);
                sectionButtonPreference.setKey(this.collapseKey);
                sectionButtonPreference.setTitle(this.collapseTitle);
                sectionButtonPreference.setIcon(this.collapseIcon);
                sectionButtonPreference.setOrder(2000);
                BannerMessagePreferenceGroup$$ExternalSyntheticLambda1 bannerMessagePreferenceGroup$$ExternalSyntheticLambda1 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda1(i);
                bannerMessagePreferenceGroup$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                sectionButtonPreference.setOnClickListener(bannerMessagePreferenceGroup$$ExternalSyntheticLambda1);
                sectionButtonPreference.setVisible(this.activeSection.isExpanded);
                super.addPreference(sectionButtonPreference);
                groupSection2.setCollapsePref(sectionButtonPreference);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        if (this.parentRecyclerView == null) {
            this.parentRecyclerView = getParentRecyclerView(preferenceViewHolder.itemView);
        }
        maybeCreateExpandCollapsePreference();
        updateVisibilities();
        if (this.showDismissedPreferences) {
            maybeCreateExpandCollapseDismissedPreference();
            updateDismissedChildrenVisibility();
        }
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getRealSuperState());
        this.activeSection.setExpanded(savedState.isActiveExpanded);
        this.dismissedSection.setExpanded(savedState.isDismissedExpanded);
        maybeCreateExpandCollapsePreference();
        updateVisibilities();
        if (this.showDismissedPreferences) {
            maybeCreateExpandCollapseDismissedPreference();
            updateDismissedChildrenVisibility();
        }
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        SavedState savedState = new SavedState(AbsSavedState.EMPTY_STATE);
        savedState.setRealSuperState(parcelableOnSaveInstanceState);
        savedState.setActiveExpanded(this.activeSection.isExpanded);
        savedState.setDismissedExpanded(this.dismissedSection.isExpanded);
        return savedState;
    }

    public final boolean removePreference(Preference preference, boolean z) {
        if (!(preference instanceof BannerMessagePreference)) {
            return false;
        }
        if (this.activeSection.getList().contains(preference)) {
            boolean zRemovePreference = super.removePreference(preference);
            if (zRemovePreference) {
                this.activeSection.getList().remove(preference);
                updateCollapsedItemCount();
                updateVisibilities();
                if (this.showDismissedPreferences && z) {
                    addDismissedPreference((BannerMessagePreference) preference);
                    super.addPreference(preference);
                }
            }
            return zRemovePreference;
        }
        if (!this.dismissedSection.getList().contains(preference)) {
            return false;
        }
        boolean zRemovePreference2 = super.removePreference(preference);
        if (zRemovePreference2) {
            this.dismissedSection.getList().remove(preference);
            NumberButtonPreference expandPref = this.dismissedSection.getExpandPref();
            if (expandPref != null) {
                expandPref.setCount(this.dismissedSection.getList().size());
            }
            updateDismissedChildrenVisibility();
        }
        return zRemovePreference2;
    }

    public boolean removePreferenceRecursively(CharSequence charSequence) {
        Preference preferenceFindPreference = findPreference(charSequence);
        if (preferenceFindPreference == null) {
            return false;
        }
        return removePreference(preferenceFindPreference, true);
    }

    public final void setCollapseTitle(CharSequence charSequence) {
        this.collapseTitle = charSequence;
    }

    public final void setExpandContentDescription(int i) {
        this.expandContentDescription = i;
        NumberButtonPreference expandPref = this.activeSection.getExpandPref();
        if (expandPref != null) {
            expandPref.setBtnContentDescription(this.expandContentDescription);
        }
    }

    public final void setExpandDismissedContentDescription(int i) {
        this.expandDismissedContentDescription = i;
        NumberButtonPreference expandPref = this.dismissedSection.getExpandPref();
        if (expandPref != null) {
            expandPref.setBtnContentDescription(this.expandDismissedContentDescription);
        }
    }

    @Override // androidx.preference.Preference
    public void setTitle(CharSequence charSequence) {
        this.expandTitle = charSequence;
    }

    public final void setVisiblePreferencesWhenCollapsedCount(int i) {
        this.visiblePreferencesWhenCollapsedCount = Math.max(1, i);
        updateVisibilities();
        updateCollapsedItemCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void toggleDismissedExpansion(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.BannerMessagePreferenceGroup.toggleDismissedExpansion(android.view.View):void");
    }

    public final void toggleExpansion(View view) {
        int iMin;
        int preferenceAdapterPosition;
        BannerMessagePreference bannerMessagePreference;
        this.handler.removeCallbacksAndMessages(null);
        boolean zAreAnimationsEnabled = areAnimationsEnabled();
        this.isAnimating = true;
        GroupSection groupSection = this.activeSection;
        if (!groupSection.isExpanded) {
            groupSection.setExpanded(true);
            NumberButtonPreference expandPref = this.activeSection.getExpandPref();
            if (expandPref != null) {
                expandPref.setVisible(false);
            }
            SectionButtonPreference collapsePref = this.activeSection.getCollapsePref();
            if (collapsePref != null) {
                collapsePref.setVisible(true);
            }
            Iterator<T> it = this.activeSection.getList().iterator();
            while (it.hasNext()) {
                ((BannerMessagePreference) it.next()).setVisible(true);
            }
            this.isAnimating = false;
            for (BannerMessagePreference bannerMessagePreference2 : this.activeSection.getList()) {
                if (zAreAnimationsEnabled) {
                    bannerMessagePreference2.signalExpand();
                }
            }
            return;
        }
        RecyclerView parentRecyclerView = getParentRecyclerView(view);
        List<BannerMessagePreference> list = this.activeSection.getList();
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new BannerMessagePreferenceGroup$toggleExpansion$$inlined$sortBy$1(i));
        }
        int i = this.visiblePreferencesWhenCollapsedCount;
        if (getCollapsiblePreferenceCount() > 0) {
            SectionButtonPreference collapsePref2 = this.activeSection.getCollapsePref();
            if (collapsePref2 != null) {
                collapsePref2.setVisible(false);
            }
            NumberButtonPreference expandPref2 = this.activeSection.getExpandPref();
            if (expandPref2 != null) {
                expandPref2.setVisible(true);
            }
        }
        if (parentRecyclerView != null && !this.activeSection.getList().isEmpty()) {
            RecyclerView.Adapter adapter = parentRecyclerView.getAdapter();
            PreferenceGroupAdapter preferenceGroupAdapter = adapter instanceof PreferenceGroupAdapter ? (PreferenceGroupAdapter) adapter : null;
            RecyclerView.LayoutManager layoutManager = parentRecyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (preferenceGroupAdapter != null && linearLayoutManager != null && (iMin = Math.min(i, this.activeSection.getList().size()) - 1) >= 0 && (preferenceAdapterPosition = preferenceGroupAdapter.getPreferenceAdapterPosition(this.activeSection.getList().get(iMin))) != -1) {
                i = linearLayoutManager.findViewByPosition(preferenceAdapterPosition) != null ? 1 : 0;
                if (i == 0 && (bannerMessagePreference = (BannerMessagePreference) CollectionsKt___CollectionsKt.firstOrNull((List) this.activeSection.getList())) != null) {
                    int preferenceAdapterPosition2 = preferenceGroupAdapter.getPreferenceAdapterPosition(bannerMessagePreference);
                    ForcedStartSmoothScroller forcedStartSmoothScroller = new ForcedStartSmoothScroller(getContext());
                    forcedStartSmoothScroller.setTargetPosition(preferenceAdapterPosition2);
                    linearLayoutManager.startSmoothScroll(forcedStartSmoothScroller);
                }
            }
        }
        int size = ((this.activeSection.getList().size() - i) + i) - 1;
        long j = (i == 0 && zAreAnimationsEnabled) ? 20L : 0L;
        Handler handler = this.handler;
        BannerMessagePreferenceGroup$$ExternalSyntheticLambda5 bannerMessagePreferenceGroup$$ExternalSyntheticLambda5 = new BannerMessagePreferenceGroup$$ExternalSyntheticLambda5();
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda5.f$0 = this;
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda5.f$1 = i;
        bannerMessagePreferenceGroup$$ExternalSyntheticLambda5.f$2 = size;
        VarHandle.storeStoreFence();
        handler.postDelayed(bannerMessagePreferenceGroup$$ExternalSyntheticLambda5, j);
    }

    public final void updateCollapsedItemCount() {
        NumberButtonPreference expandPref = this.activeSection.getExpandPref();
        if (expandPref != null) {
            expandPref.setCount(getCollapsiblePreferenceCount());
        }
        NumberButtonPreference expandPref2 = this.activeSection.getExpandPref();
        if (expandPref2 != null) {
            expandPref2.setCount(getCollapsiblePreferenceCount());
        }
    }

    public final void updateDismissedChildrenVisibility() {
        GroupSection groupSection;
        int size = this.dismissedSection.getList().size();
        boolean z = false;
        int i = 0;
        while (true) {
            groupSection = this.dismissedSection;
            if (i >= size) {
                break;
            }
            groupSection.getList().get(i).setVisible(this.dismissedSection.isExpanded);
            i++;
        }
        NumberButtonPreference expandPref = groupSection.getExpandPref();
        if (expandPref != null) {
            GroupSection groupSection2 = this.dismissedSection;
            expandPref.setVisible((groupSection2.isExpanded || groupSection2.getList().isEmpty()) ? false : true);
        }
        SectionButtonPreference collapsePref = this.dismissedSection.getCollapsePref();
        if (collapsePref != null) {
            GroupSection groupSection3 = this.dismissedSection;
            if (groupSection3.isExpanded && !groupSection3.getList().isEmpty()) {
                z = true;
            }
            collapsePref.setVisible(z);
        }
    }

    public final void updateVisibilities() {
        List<BannerMessagePreference> list = this.activeSection.getList();
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new BannerMessagePreferenceGroup$toggleExpansion$$inlined$sortBy$1(2));
        }
        int i = 0;
        for (BannerMessagePreference bannerMessagePreference : this.activeSection.getList()) {
            if (this.activeSection.isExpanded || i < this.visiblePreferencesWhenCollapsedCount) {
                bannerMessagePreference.signalExpand();
                i++;
            } else {
                bannerMessagePreference.signalCollapse(true, null);
            }
        }
        if (this.isAnimating) {
            return;
        }
        NumberButtonPreference expandPref = this.activeSection.getExpandPref();
        if (expandPref != null) {
            expandPref.setVisible(!this.activeSection.isExpanded && getCollapsiblePreferenceCount() > 0);
        }
        SectionButtonPreference collapsePref = this.activeSection.getCollapsePref();
        if (collapsePref != null) {
            collapsePref.setVisible(this.activeSection.isExpanded && getCollapsiblePreferenceCount() > 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupSection {
        private SectionButtonPreference collapsePref;
        private NumberButtonPreference expandPref;
        public boolean isExpanded;
        private final List<BannerMessagePreference> list;

        public GroupSection(List<BannerMessagePreference> list, boolean z, NumberButtonPreference numberButtonPreference, SectionButtonPreference sectionButtonPreference) {
            this.list = list;
            this.isExpanded = z;
            this.expandPref = numberButtonPreference;
            this.collapsePref = sectionButtonPreference;
        }

        public final SectionButtonPreference getCollapsePref() {
            return this.collapsePref;
        }

        public final NumberButtonPreference getExpandPref() {
            return this.expandPref;
        }

        public final List<BannerMessagePreference> getList() {
            return this.list;
        }

        public final void setCollapsePref(SectionButtonPreference sectionButtonPreference) {
            this.collapsePref = sectionButtonPreference;
        }

        public final void setExpandPref(NumberButtonPreference numberButtonPreference) {
            this.expandPref = numberButtonPreference;
        }

        public final void setExpanded(boolean z) {
            this.isExpanded = z;
        }

        public /* synthetic */ GroupSection() {
            this(new ArrayList(), false, null, null);
        }
    }

    public final boolean removePreferenceRecursively(CharSequence charSequence, boolean z) {
        Preference preferenceFindPreference = findPreference(charSequence);
        if (preferenceFindPreference == null) {
            return false;
        }
        return removePreference(preferenceFindPreference, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends Preference.BaseSavedState {
        public boolean isActiveExpanded;
        public boolean isDismissedExpanded;
        private Parcelable realSuperState;
        public static final Companion Companion = new Companion();
        public static final Parcelable.Creator<SavedState> CREATOR = new BannerMessagePreferenceGroup$SavedState$Companion$CREATOR$1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.isActiveExpanded = parcel.readInt() == 1;
            this.isDismissedExpanded = parcel.readInt() == 1;
            this.realSuperState = parcel.readParcelable(SavedState.class.getClassLoader());
        }

        public final Parcelable getRealSuperState() {
            return this.realSuperState;
        }

        public final void setActiveExpanded(boolean z) {
            this.isActiveExpanded = z;
        }

        public final void setDismissedExpanded(boolean z) {
            this.isDismissedExpanded = z;
        }

        public final void setRealSuperState(Parcelable parcelable) {
            this.realSuperState = parcelable;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.isActiveExpanded ? 1 : 0);
            parcel.writeInt(this.isDismissedExpanded ? 1 : 0);
            parcel.writeParcelable(this.realSuperState, i);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public final boolean addPreference(Preference preference, boolean z) {
        if (!(preference instanceof BannerMessagePreference)) {
            return false;
        }
        if (!z) {
            return addPreference(preference);
        }
        if (!this.showDismissedPreferences) {
            return false;
        }
        addDismissedPreference((BannerMessagePreference) preference);
        super.addPreference(preference);
        return true;
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean removePreference(Preference preference) {
        return removePreference(preference, true);
    }

    public BannerMessagePreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public BannerMessagePreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ BannerMessagePreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public BannerMessagePreferenceGroup(Context context) {
        this(context, null, 0, 14, 0);
    }
}
