package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExpandablePreference extends PreferenceGroup implements Expandable {
    public static final Companion Companion = new Companion();
    private ImageView expandIcon;
    public boolean isDirty;
    public boolean isExpanded;
    private OnPreferenceExpansionStateChangeListener onPreferenceExpansionStateChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPreferenceExpansionStateChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.ExpandablePreference$onBindViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ExpandablePreference this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandablePreference expandablePreference = this.this$0;
            expandablePreference.isExpanded = !expandablePreference.isExpanded;
            expandablePreference.isDirty = true;
            expandablePreference.updateExpandedState();
            expandablePreference.notifyChanged();
        }
    }

    public ExpandablePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.isDirty = true;
        setLayoutResource(R.layout.settingslib_expressive_preference);
        setWidgetLayoutResource(com.android.settingslib.widget.preference.expandable.R.layout.settingslib_widget_expandable_icon);
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean addPreference(Preference preference) {
        preference.setVisible(this.isExpanded);
        return super.addPreference(preference);
    }

    public final OnPreferenceExpansionStateChangeListener getOnPreferenceExpansionStateChangeListener() {
        return null;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        this.expandIcon = (ImageView) preferenceViewHolder.findViewById(com.android.settingslib.widget.preference.expandable.R.id.expand_icon);
        updateExpandedState();
        View view = preferenceViewHolder.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
        View view2 = preferenceViewHolder.itemView;
        ViewCompat.replaceAccessibilityAction(view2, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, getContext().getString(this.isExpanded ? R.string.settingslib_expressive_text_collapse : R.string.settingslib_expressive_text_expand), null);
        ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: com.android.settingslib.widget.ExpandablePreference$updateAccessibilityState$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfoCompat);
                if (this.this$0.isExpanded) {
                    accessibilityNodeInfoCompat.setExpandedState(3);
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE);
                } else {
                    accessibilityNodeInfoCompat.setExpandedState(1);
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
                }
            }
        });
        new ViewCompat.AnonymousClass2(R.id.tag_state_description, CharSequence.class, 64, 30, 1).set(view2, getContext().getString(this.isExpanded ? R.string.settingslib_expressive_expanded_state_expanded : R.string.settingslib_expressive_expanded_state_collapsed));
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean onPrepareAddPreference(Preference preference) {
        preference.setVisible(this.isExpanded);
        super.onPrepareAddPreference(preference);
        return true;
    }

    @Override // com.android.settingslib.widget.Expandable
    public void setExpanded(boolean z) {
        if (this.isExpanded == z) {
            return;
        }
        this.isExpanded = z;
        this.isDirty = true;
        updateExpandedState();
        notifyChanged();
    }

    public final void setOnPreferenceExpansionStateChangeListener(OnPreferenceExpansionStateChangeListener onPreferenceExpansionStateChangeListener) {
    }

    public final void updateExpandedState() {
        float f;
        ImageView imageView = this.expandIcon;
        if (imageView != null) {
            boolean z = this.isExpanded;
            if (z) {
                f = 180.0f;
            } else {
                if (z) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        if (this.isDirty) {
            IntIterator it = RangesKt___RangesKt.until(0, getPreferenceCount()).iterator();
            while (it.hasNext()) {
                getPreference(it.nextInt()).setVisible(this.isExpanded);
            }
            this.isDirty = false;
        }
    }

    public ExpandablePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public ExpandablePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ ExpandablePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public ExpandablePreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
