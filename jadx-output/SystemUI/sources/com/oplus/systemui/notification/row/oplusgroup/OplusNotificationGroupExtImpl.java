package com.oplus.systemui.notification.row.oplusgroup;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.NotificationHeaderView;
import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.icon.SharedIconManager;
import com.oplus.systemui.notification.row.group.OplusNotificationGroupExt;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.statusbar.util.MCSUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationGroupExtImpl implements OplusNotificationGroupExt {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationGroupExtImpl";
    private final Lazy aodTransition;
    private final CoroutineScope applicationScope;
    public int collapsedBottomPadding;
    public int collapsedBottomPaddingSingle;
    public int contentPaddingEnd;
    public int contentPaddingStart;
    private final Context context;
    private final OplusNotificationGroupExtImpl$expandHeaderButtonDelegate$1 expandHeaderButtonDelegate = new OplusNotificationGroupExtImpl$expandHeaderButtonDelegate$1();
    private FrameLayout expandedPill;
    public int groupCollapsedTopPadding;
    public int groupCollapsedTopPaddingSingle;
    public int groupCollapsedTopPaddingSingleTransition;
    private final GroupIconManager groupIconManager;
    private NotificationHeaderViewWrapper headerWrapper;
    private CachingIconView icon;
    public final boolean isMiddleOrHighAnimLevel;
    private TextView numberView;
    private ViewGroup oplusCollapsedHeaderBage;
    private ViewGroup oplusExpandHeader;
    private OplusGroupNotificationRowIconView oplusIcon;
    public int scaleHeaderHeight;
    private final SharedIconManager sharedIconManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$T9htqLLYyx4Rlll7nvMgAUHYJpY(OplusNotificationGroupExtImpl oplusNotificationGroupExtImpl, boolean z) {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorTwoDeviceExpLessThanC = FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC();
        int i = zIsFlavorTwoDeviceExpLessThanC ? R.drawable.oplus_notification_small_icon_roundbg_circle : FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? R.drawable.oplus_notification_small_icon_roundbg_oneplus : R.drawable.oplus_notification_small_icon_roundbg;
        OplusGroupNotificationRowIconView oplusGroupNotificationRowIconView = oplusNotificationGroupExtImpl.oplusIcon;
        if (oplusGroupNotificationRowIconView != null) {
            oplusGroupNotificationRowIconView.setBackground(oplusNotificationGroupExtImpl.context.getDrawable(i));
        }
        OplusGroupNotificationRowIconView oplusGroupNotificationRowIconView2 = oplusNotificationGroupExtImpl.oplusIcon;
        if (oplusGroupNotificationRowIconView2 != null) {
            oplusGroupNotificationRowIconView2.setClipToOutline((zIsFlavorTwoDeviceExpLessThanC && z) ? false : true);
        }
        OplusGroupNotificationRowIconView oplusGroupNotificationRowIconView3 = oplusNotificationGroupExtImpl.oplusIcon;
        if (oplusGroupNotificationRowIconView3 != null) {
            oplusGroupNotificationRowIconView3.invalidateOutline();
        }
        return Unit.INSTANCE;
    }

    public OplusNotificationGroupExtImpl(GroupIconManager groupIconManager, SharedIconManager sharedIconManager, Context context, Lazy lazy, CoroutineScope coroutineScope) {
        this.groupIconManager = groupIconManager;
        this.sharedIconManager = sharedIconManager;
        this.context = context;
        this.aodTransition = lazy;
        this.applicationScope = coroutineScope;
        this.isMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(context, false);
    }

    public static boolean isSingleLineEmpty(NotificationChildrenContainer notificationChildrenContainer) {
        for (ExpandableNotificationRow expandableNotificationRow : notificationChildrenContainer.getAttachedChildren()) {
            if (expandableNotificationRow.getSingleLineView() != null && expandableNotificationRow.getSingleLineView().getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachCollapsedGroupBadge(android.view.NotificationHeaderView r12, com.android.internal.widget.CachingIconView r13, com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl.attachCollapsedGroupBadge(android.view.NotificationHeaderView, com.android.internal.widget.CachingIconView, com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer):void");
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void flushIcon(NotificationChildrenContainer notificationChildrenContainer) {
        NotificationHeaderView groupHeader;
        ExpandableNotificationRow containingNotification = notificationChildrenContainer.getContainingNotification();
        if ((containingNotification == null || !containingNotification.isChildInGroup()) && (groupHeader = notificationChildrenContainer.getGroupHeader()) != null) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.headerWrapper;
            CachingIconView cachingIconView = notificationHeaderViewWrapper != null ? notificationHeaderViewWrapper.mIcon : null;
            this.icon = cachingIconView;
            if (cachingIconView != null) {
                attachCollapsedGroupBadge(groupHeader, cachingIconView, notificationChildrenContainer);
            }
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public int getCollapsedBottomPadding(Resources resources, int i, boolean z) {
        return z ? this.collapsedBottomPaddingSingle : this.collapsedBottomPadding;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final int getExpandedBottomPadding(int i, boolean z) {
        throw null;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final int getFirstYPosition(boolean z, float f, boolean z2, boolean z3, int i) {
        if (z2 || !z3) {
            return (!z || z3) ? i : (int) (i * f);
        }
        return 0;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public int getGroupTopMargin(boolean z, boolean z2, float f, int i, boolean z3, boolean z4, NotificationChildrenContainer notificationChildrenContainer) {
        int i2 = (z3 || isSingleLineEmpty(notificationChildrenContainer)) ? z4 ? this.groupCollapsedTopPaddingSingleTransition : this.groupCollapsedTopPaddingSingle : this.groupCollapsedTopPadding;
        return z ? (int) NotificationUtils.interpolate(i2, i, f) : z2 ? i : i2;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public int getGroupTopPaddingWhenCollapsed(int i, boolean z, NotificationChildrenContainer notificationChildrenContainer) {
        return (z || isSingleLineEmpty(notificationChildrenContainer)) ? this.groupCollapsedTopPaddingSingleTransition : this.groupCollapsedTopPadding;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public int getMinExpandHeight(HybridNotificationView hybridNotificationView, int i) {
        if (hybridNotificationView != null) {
            int height = hybridNotificationView.getHeight();
            if (height == 0) {
                height = Math.max(height, hybridNotificationView.getMeasuredHeight());
            }
            if (height > 0) {
                return height;
            }
        }
        return i;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public ViewGroup getOplusExpandGroupHeaderView() {
        return this.oplusExpandHeader;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final int getScaleHeaderHeight(int i) {
        throw null;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void initDimens(Resources resources) throws Resources.NotFoundException {
        this.groupCollapsedTopPadding = resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_top_padding);
        this.groupCollapsedTopPaddingSingle = resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_top_padding_single);
        this.groupCollapsedTopPaddingSingleTransition = resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_top_padding_single_transition);
        this.contentPaddingStart = resources.getDimensionPixelOffset(R.dimen.oplus_notification_content_margin_start);
        this.contentPaddingEnd = resources.getDimensionPixelOffset(R.dimen.oplus_notification_content_margin_end);
        resources.getDimensionPixelOffset(R.dimen.notification_expand_button_margin_left);
        this.collapsedBottomPadding = resources.getDimensionPixelOffset(R.dimen.notification_children_collapsed_bottom_padding);
        this.collapsedBottomPaddingSingle = resources.getDimensionPixelOffset(R.dimen.notification_children_collapsed_bottom_padding_single);
        this.scaleHeaderHeight = NotificationUtils.getFontScaledHeight(R.dimen.notification_children_container_top_padding, this.context) + NotificationUtils.getFontScaledHeight(R.dimen.notification_children_container_margin_top, this.context);
    }

    public final void initIcon(NotificationChildrenContainer notificationChildrenContainer) {
        NotificationEntry entry;
        CachingIconView cachingIconView;
        NotificationHeaderViewWrapper notificationHeaderWrapper;
        ExpandableNotificationRow expandableNotificationRow = (notificationChildrenContainer == null || (notificationHeaderWrapper = notificationChildrenContainer.getNotificationHeaderWrapper()) == null) ? null : notificationHeaderWrapper.mRow;
        if (expandableNotificationRow == null || !expandableNotificationRow.isChildInGroup()) {
            CachingIconView cachingIconView2 = this.icon;
            if (cachingIconView2 != null) {
                this.groupIconManager.setOriginalIconColor(Integer.valueOf(cachingIconView2.getOriginalIconColor()));
            }
            if (expandableNotificationRow == null || (entry = expandableNotificationRow.getEntry()) == null || (cachingIconView = this.oplusIcon) == null) {
                return;
            }
            GroupIconManager groupIconManager = this.groupIconManager;
            TextView textView = this.numberView;
            FrameLayout frameLayout = this.expandedPill;
            OplusNotificationGroupExtImpl$$ExternalSyntheticLambda0 oplusNotificationGroupExtImpl$$ExternalSyntheticLambda0 = new OplusNotificationGroupExtImpl$$ExternalSyntheticLambda0();
            oplusNotificationGroupExtImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            groupIconManager.initEntryIconDrawable(entry, cachingIconView, textView, frameLayout, false, oplusNotificationGroupExtImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void layoutHeader(NotificationChildrenContainer notificationChildrenContainer) {
        View view;
        int collapsedHeight = notificationChildrenContainer.getCollapsedHeight();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.headerWrapper;
        if (notificationHeaderViewWrapper != null && (view = notificationHeaderViewWrapper.mView) != null) {
            view.layout(0, 0, view.getMeasuredWidth(), collapsedHeight);
        }
        ViewGroup viewGroup = this.oplusCollapsedHeaderBage;
        if (viewGroup != null) {
            viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), collapsedHeight);
        }
        ViewGroup viewGroup2 = this.oplusExpandHeader;
        if (viewGroup2 != null) {
            viewGroup2.layout(0, 0, viewGroup2.getMeasuredWidth(), notificationChildrenContainer.getHeaderHeight());
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void measureOplusExpandHeader(NotificationChildrenContainer notificationChildrenContainer, int i, int i2) {
        ViewGroup viewGroup = this.oplusExpandHeader;
        if (viewGroup != null) {
            viewGroup.measure(i, i2);
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void onChildrenViewAdded(NotificationChildrenContainer notificationChildrenContainer, View view) {
        NotificationHeaderViewWrapper notificationHeaderWrapper;
        View view2;
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        View overlay;
        ViewGroup viewGroup = this.oplusExpandHeader;
        if (viewGroup != null) {
            viewGroup.bringToFront();
        }
        if (notificationChildrenContainer != null && (notificationChildrenContainerOverlayEx = notificationChildrenContainer.mOverlayEx) != null && (overlay = notificationChildrenContainerOverlayEx.getOverlay()) != null) {
            overlay.bringToFront();
        }
        if (notificationChildrenContainer == null || (notificationHeaderWrapper = notificationChildrenContainer.getNotificationHeaderWrapper()) == null || (view2 = notificationHeaderWrapper.mView) == null) {
            return;
        }
        view2.bringToFront();
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void onRemoveTransientView(View view) {
        super.onRemoveTransientView(view);
        ((NotificationAodTransition) this.aodTransition.get()).onRemoveView(view);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void reInflate(NotificationChildrenContainer notificationChildrenContainer, View.OnClickListener onClickListener) throws PackageManager.NameNotFoundException {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        NotificationHeaderView groupHeader = notificationChildrenContainer.getGroupHeader();
        if (groupHeader == null) {
            return;
        }
        this.icon = groupHeader.findViewById(android.R.id.icon);
        notificationChildrenContainer.removeView(this.oplusExpandHeader);
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(this.context).cloneInContext(this.context);
        Trace.traceBegin(8L, "inflateExpandGroupHeader");
        ViewGroup viewGroup = (ViewGroup) layoutInflaterCloneInContext.inflate(R.layout.oplus_notification_expand_group_header, (ViewGroup) notificationChildrenContainer, false);
        Trace.traceEnd(8L);
        this.oplusExpandHeader = viewGroup;
        TextView textView = (TextView) groupHeader.findViewById(android.R.id.centerInside);
        CharSequence text = textView != null ? textView.getText() : null;
        String string = this.context.getString(android.R.string.global_action_lockdown);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.oplus_notification_expand_group_header_title);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.oplus_notification_expand_group_header_button);
        if (textView2 != null) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.headerWrapper;
            if (notificationHeaderViewWrapper != null && (expandableNotificationRow = notificationHeaderViewWrapper.mRow) != null && (entry = expandableNotificationRow.getEntry()) != null && (sbn = entry.getSbn()) != null) {
                CharSequence mcsCustomProperty = MCSUtil.getMcsCustomProperty(this.context.getPackageManager(), sbn, "isSupportMcsCustomGroupTitle", "oplus_mcs_custom_group_name");
                if (mcsCustomProperty == null) {
                    mcsCustomProperty = text;
                }
                if (mcsCustomProperty != null) {
                    text = mcsCustomProperty;
                }
            }
            textView2.setText(text);
        }
        if (imageView != null) {
            imageView.setContentDescription(string);
            imageView.setAccessibilityDelegate(this.expandHeaderButtonDelegate);
        }
        updateHeaderColor(textView2, imageView);
        viewGroup.setAlpha(0.0f);
        viewGroup.setOnClickListener(onClickListener);
        notificationChildrenContainer.addView(viewGroup, 0);
        CachingIconView cachingIconView = this.icon;
        if (cachingIconView != null) {
            attachCollapsedGroupBadge(groupHeader, cachingIconView, notificationChildrenContainer);
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void recreateOplusNotificationHeader(NotificationChildrenContainer notificationChildrenContainer, View.OnClickListener onClickListener, boolean z) throws PackageManager.NameNotFoundException {
        ExpandableNotificationRow containingNotification = notificationChildrenContainer.getContainingNotification();
        if (containingNotification == null || !containingNotification.isChildInGroup()) {
            this.headerWrapper = notificationChildrenContainer.getNotificationHeaderWrapper();
            NotificationHeaderView groupHeader = notificationChildrenContainer.getGroupHeader();
            NotificationTopLineView notificationTopLineViewFindViewById = groupHeader != null ? groupHeader.findViewById(android.R.id.reconfigurable) : null;
            if (notificationTopLineViewFindViewById != null) {
                notificationTopLineViewFindViewById.setVisibility(8);
            }
            if (notificationChildrenContainer.mChildrenExpanded) {
                ViewGroup viewGroup = this.oplusExpandHeader;
                if (Intrinsics.areEqual(viewGroup != null ? Float.valueOf(viewGroup.getAlpha()) : null, 1.0f)) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        ExpandableNotificationRow containingNotification2 = notificationChildrenContainer.getContainingNotification();
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Should skip groupHeader recreate of row ", containingNotification2 != null ? containingNotification2.getKey() : null, "OplusNotificationGroupExtImpl-->", "SystemUi--Notification");
                    }
                    NotificationHeaderView groupHeader2 = notificationChildrenContainer.getGroupHeader();
                    if (groupHeader2 != null) {
                        groupHeader2.setVisibility(8);
                    }
                    flushIcon(notificationChildrenContainer);
                    notificationChildrenContainer.mOverlayEx.onOplusNotificationHeaderCreated(notificationChildrenContainer.getGroupHeader(), this.oplusExpandHeader);
                    return;
                }
            }
            reInflate(notificationChildrenContainer, onClickListener);
            notificationChildrenContainer.mOverlayEx.onOplusNotificationHeaderCreated(notificationChildrenContainer.getGroupHeader(), this.oplusExpandHeader);
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void setExpandButtonNumber(int i) {
        TextView textView;
        CharSequence text;
        String strValueOf = String.valueOf(i);
        TextView textView2 = this.numberView;
        if (Intrinsics.areEqual((textView2 == null || (text = textView2.getText()) == null) ? null : text.toString(), strValueOf) || (textView = this.numberView) == null) {
            return;
        }
        textView.setText(strValueOf);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final void updateGroupHeaderColor() {
        ViewGroup viewGroup = this.oplusExpandHeader;
        if (viewGroup == null) {
            return;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.oplus_notification_expand_group_header_title);
        OplusNotificationExpandGroupHeaderImageView oplusNotificationExpandGroupHeaderImageView = (OplusNotificationExpandGroupHeaderImageView) viewGroup.findViewById(R.id.oplus_notification_expand_group_header_button);
        updateHeaderColor(textView, oplusNotificationExpandGroupHeaderImageView);
        if (oplusNotificationExpandGroupHeaderImageView != null) {
            oplusNotificationExpandGroupHeaderImageView.refreshMaterialBackground();
        }
    }

    public final void updateHeaderColor(TextView textView, ImageView imageView) {
        int qSDateTimeColor = NotificationColorUtil.getQSDateTimeColor(this.context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusNotificationGroupExtImpl-->updateHeaderColor");
        }
        if (textView != null) {
            textView.setTextColor(qSDateTimeColor);
        }
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(qSDateTimeColor));
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final void updatePillBgAndNumberColor() {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.headerWrapper;
        if (notificationHeaderViewWrapper == null || (expandableNotificationRow = notificationHeaderViewWrapper.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null) {
            return;
        }
        this.groupIconManager.updatePillBgAndNumberColor(this.expandedPill, this.numberView, entry);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public void updateSingleLinePadding(ExpandableNotificationRow expandableNotificationRow, int i) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        View expandButton;
        int i2 = this.contentPaddingStart;
        int measuredWidth = (i != 0 || (notificationHeaderViewWrapper = this.headerWrapper) == null || (expandButton = notificationHeaderViewWrapper.getExpandButton()) == null) ? this.contentPaddingEnd : expandButton.getMeasuredWidth();
        HybridNotificationView singleLineView = expandableNotificationRow.getSingleLineView();
        if (singleLineView != null) {
            singleLineView.setPaddingRelative(i2, singleLineView.getPaddingTop(), measuredWidth, singleLineView.getPaddingBottom());
        }
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final void updateSummaryGroupBadgeShadow(float f) {
        this.groupIconManager.updateGroupBadgePillShadow(this.expandedPill, false, true, f);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public final void updateSummaryHeaderBlurRadius(float f) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.oplusExpandHeader;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(f);
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(1.0f - f, 0.0f, 1.0f);
        FrameLayout frameLayout = this.expandedPill;
        if (frameLayout != null) {
            frameLayout.setScaleX(fCoerceIn);
            frameLayout.setScaleY(fCoerceIn);
        }
        if (this.isMiddleOrHighAnimLevel && (viewGroup = this.oplusExpandHeader) != null) {
            if (f <= 0.0f) {
                viewGroup.setRenderEffect(null);
            } else {
                float f2 = (1.0f - f) * 30.0f;
                viewGroup.setRenderEffect(RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.CLAMP));
            }
        }
    }
}
