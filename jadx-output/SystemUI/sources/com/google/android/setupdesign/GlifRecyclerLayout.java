package com.google.android.setupdesign;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.items.ItemHierarchy;
import com.google.android.setupdesign.items.ItemInflater;
import com.google.android.setupdesign.items.RecyclerItemAdapter;
import com.google.android.setupdesign.template.RecyclerMixin;
import com.google.android.setupdesign.template.RecyclerViewScrollHandlingDelegate;
import com.google.android.setupdesign.template.RequireScrollMixin;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class GlifRecyclerLayout extends GlifLayout {
    public AnonymousClass1 onRecyclerViewScrollListener;
    public AnonymousClass2 onScrollChangedListener;
    public RecyclerMixin recyclerMixin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.GlifRecyclerLayout$1, reason: invalid class name */
    public final class AnonymousClass1 extends RecyclerView.OnScrollListener {
        public /* synthetic */ GlifRecyclerLayout this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            this.this$0.updateFooterBarBackground();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.GlifRecyclerLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnScrollChangedListener {
        public /* synthetic */ GlifRecyclerLayout this$0;

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            this.this$0.updateFooterBarBackground();
        }
    }

    public GlifRecyclerLayout(Context context) throws Resources.NotFoundException {
        super(context, 0, 0);
        init$1(null, 0);
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup findContainer(int i) {
        if (i == 0) {
            i = R.id.sud_recycler_view;
        }
        return super.findContainer(i);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public final View findManagedViewById(int i) {
        View viewFindViewById;
        View header = this.recyclerMixin.getHeader();
        return (header == null || (viewFindViewById = header.findViewById(i)) == null) ? super.findViewById(i) : viewFindViewById;
    }

    public RecyclerView.Adapter getAdapter() {
        return this.recyclerMixin.getAdapter();
    }

    public Drawable getDivider() {
        return this.recyclerMixin.getDivider();
    }

    @Deprecated
    public int getDividerInset() {
        return this.recyclerMixin.getDividerInset();
    }

    public int getDividerInsetEnd() {
        return this.recyclerMixin.getDividerInsetEnd();
    }

    public int getDividerInsetStart() {
        return this.recyclerMixin.getDividerInsetStart();
    }

    public RecyclerView getRecyclerView() {
        return this.recyclerMixin.getRecyclerView();
    }

    public final void init$1(AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        if (isInEditMode()) {
            return;
        }
        RecyclerMixin recyclerMixin = this.recyclerMixin;
        GlifRecyclerLayout glifRecyclerLayout = recyclerMixin.templateLayout;
        Context context = glifRecyclerLayout.getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudRecyclerMixin, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            ItemInflater itemInflater = new ItemInflater(context);
            XmlResourceParser xml = itemInflater.getResources().getXml(resourceId);
            try {
                Object objInflate = itemInflater.inflate(xml);
                xml.close();
                RecyclerItemAdapter recyclerItemAdapter = new RecyclerItemAdapter((ItemHierarchy) objInflate, glifRecyclerLayout.shouldApplyPartnerHeavyThemeResource(), glifRecyclerLayout.useFullDynamicColor());
                recyclerItemAdapter.setHasStableIds(typedArrayObtainStyledAttributes.getBoolean(4, false));
                recyclerMixin.setAdapter(recyclerItemAdapter);
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        }
        if (recyclerMixin.isDividerDisplay) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
            if (dimensionPixelSize != -1) {
                recyclerMixin.setDividerInset(dimensionPixelSize);
            } else {
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
                int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
                if (PartnerStyleHelper.shouldApplyPartnerResource(glifRecyclerLayout)) {
                    PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
                    PartnerConfig partnerConfig = PartnerConfig.CONFIG_LAYOUT_MARGIN_START;
                    if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                        dimensionPixelSize2 = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f);
                    }
                    PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
                    PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_LAYOUT_MARGIN_END;
                    if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
                        dimensionPixelSize3 = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, 0.0f);
                    }
                }
                recyclerMixin.dividerInsetStart = dimensionPixelSize2;
                recyclerMixin.dividerInsetEnd = dimensionPixelSize3;
                recyclerMixin.updateDivider();
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            typedArrayObtainStyledAttributes.recycle();
        }
        registerMixin(RecyclerMixin.class, this.recyclerMixin);
        RequireScrollMixin requireScrollMixin = (RequireScrollMixin) getMixin(RequireScrollMixin.class);
        getRecyclerView();
        requireScrollMixin.setScrollHandlingDelegate(new RecyclerViewScrollHandlingDelegate());
        View viewFindManagedViewById = findManagedViewById(R.id.sud_landscape_content_area);
        if (viewFindManagedViewById != null) {
            tryApplyPartnerCustomizationContentPaddingTopStyle(viewFindManagedViewById);
        }
        updateLandscapeMiddleHorizontalSpacing();
        if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            initScrollingListener();
        }
        initBackButton();
    }

    @Override // com.google.android.setupdesign.GlifLayout
    public final void initScrollingListener() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.onRecyclerViewScrollListener = anonymousClass1;
            recyclerView.addOnScrollListener(anonymousClass1);
        }
        ScrollView headerScrollView = getHeaderScrollView();
        if (headerScrollView != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            this.onScrollChangedListener = anonymousClass2;
            headerScrollView.getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
        }
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AnonymousClass1 anonymousClass1;
        super.onDetachedFromWindow();
        ScrollView headerScrollView = getHeaderScrollView();
        if (headerScrollView != null && headerScrollView.getViewTreeObserver() != null) {
            headerScrollView.getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (anonymousClass1 = this.onRecyclerViewScrollListener) == null) {
            return;
        }
        recyclerView.removeOnScrollListener(anonymousClass1);
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            i = GlifLayout.isEmbeddedActivityOnePaneEnabled(getContext()) ? isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_recycler_embedded_template : R.layout.sud_glif_recycler_embedded_template : isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_recycler_template : PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_recycler_template_two_pane : R.layout.sud_glif_recycler_template;
        }
        return super.onInflateTemplate(layoutInflater, i);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        updateFooterBarBackground();
        super.onLayout(z, i, i2, i3, i4);
        RecyclerMixin recyclerMixin = this.recyclerMixin;
        if (recyclerMixin.divider == null) {
            recyclerMixin.updateDivider();
        }
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public void onTemplateInflated() {
        View viewFindViewById = findViewById(R.id.sud_recycler_view);
        if (viewFindViewById instanceof RecyclerView) {
            this.recyclerMixin = new RecyclerMixin(this, (RecyclerView) viewFindViewById);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("GlifRecyclerLayout should use a template with recycler view");
        }
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.recyclerMixin.setAdapter(adapter);
    }

    @Deprecated
    public void setDividerInset(int i) {
        this.recyclerMixin.setDividerInset(i);
    }

    public void setDividerItemDecoration(DividerItemDecoration dividerItemDecoration) {
        this.recyclerMixin.setDividerItemDecoration(dividerItemDecoration);
    }

    public final void updateFooterBarBackground() {
        if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            ScrollView headerScrollView = getHeaderScrollView();
            RecyclerView recyclerView = getRecyclerView();
            boolean z = false;
            if (headerScrollView != null || recyclerView != null) {
                boolean z2 = headerScrollView != null && headerScrollView.canScrollVertically(1);
                boolean zCanScrollVertically = recyclerView.canScrollVertically(1);
                if (z2 || zCanScrollVertically) {
                    z = true;
                }
            }
            updateBackgroundColor(!z);
        }
    }

    public GlifRecyclerLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        init$1(attributeSet, 0);
    }

    @TargetApi(11)
    public GlifRecyclerLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        init$1(attributeSet, i);
    }
}
