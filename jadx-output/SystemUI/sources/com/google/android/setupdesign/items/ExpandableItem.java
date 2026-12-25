package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.LayoutStyler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExpandableItem extends Item implements View.OnClickListener {
    public final AnonymousClass1 accessibilityDelegate;
    public boolean canExpanded;
    public View expandedContent;
    public int expandedLayoutRes;
    public boolean isExpanded;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.setupdesign.items.ExpandableItem$1] */
    public ExpandableItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isExpanded = false;
        this.canExpanded = true;
        this.expandedLayoutRes = 0;
        this.expandedContent = null;
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(ExpandableItem.this.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableItem.this.setExpanded(!r1.isExpanded);
                return true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudExpandableItem);
        this.expandedLayoutRes = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_expandable;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        super.onBindView(view);
        view.setClickable(false);
        View viewFindViewById = view.findViewById(R.id.sud_items_expand_button);
        if (viewFindViewById != null) {
            if (this.canExpanded) {
                viewFindViewById.setOnClickListener(this);
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.sud_items_expandable_content_container);
        if (viewFindViewById2 != null) {
            View view2 = this.expandedContent;
            if (view2 != null) {
                ((ViewGroup) view2.getParent()).removeView(this.expandedContent);
                ((ViewGroup) viewFindViewById2).addView(this.expandedContent);
            } else {
                if (this.expandedLayoutRes != 0) {
                    ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
                    viewGroup.addView(LayoutInflater.from(viewFindViewById2.getContext()).inflate(this.expandedLayoutRes, viewGroup, false));
                }
                if (this.isExpanded) {
                    viewFindViewById2.setVisibility(0);
                } else {
                    viewFindViewById2.setVisibility(8);
                }
            }
        }
        ViewCompat.setAccessibilityDelegate(view, this.accessibilityDelegate);
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            LayoutStyler.applyPartnerCustomizationLayoutPaddingStyle(view);
        }
        view.setFocusable(false);
        ImageView imageView = (ImageView) view.findViewById(R.id.sud_items_expand_button);
        if (imageView != null) {
            if (this.isExpanded) {
                imageView.setImageResource(R.drawable.sud_items_collapse_button_icon);
            } else {
                imageView.setImageResource(R.drawable.sud_items_expand_button_icon);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.sud_items_expand_button && this.canExpanded) {
            setExpanded(!this.isExpanded);
            ImageView imageView = (ImageView) view.findViewById(R.id.sud_items_expand_button);
            if (imageView != null) {
                if (this.isExpanded) {
                    imageView.setImageResource(R.drawable.sud_items_collapse_button_icon);
                } else {
                    imageView.setImageResource(R.drawable.sud_items_expand_button_icon);
                }
            }
        }
    }

    public void setCanExpanded(boolean z) {
        this.canExpanded = z;
        notifyItemChanged();
    }

    public void setExpanded(boolean z) {
        if (this.isExpanded == z) {
            return;
        }
        this.isExpanded = z;
        notifyItemChanged();
    }

    public void setExpandedLayoutRes(int i) {
        this.expandedLayoutRes = i;
    }

    public void setExpandedView(View view) {
        this.expandedContent = view;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.setupdesign.items.ExpandableItem$1] */
    public ExpandableItem(Context context) {
        this.isExpanded = false;
        this.canExpanded = true;
        this.expandedLayoutRes = 0;
        this.expandedContent = null;
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(ExpandableItem.this.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableItem.this.setExpanded(!r1.isExpanded);
                return true;
            }
        };
    }
}
