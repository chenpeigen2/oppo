package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.Rect;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.bubbles.DragZone;
import com.android.wm.shell.shared.bubbles.DraggedObject;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.heytap.accessory.constant.AFConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DragZoneFactory {
    public static final Companion Companion = new Companion(null);
    public static final int EXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_SMALL_TABLET_DP = 625;
    public static final int EXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_TABLET_DP = 578;
    private int bubbleBarDropTargetPaddingHorizontal;
    private final BubbleBarPropertiesProvider bubbleBarPropertiesProvider;
    private int bubbleDragZoneFoldableSize;
    private int bubbleDragZoneTabletSize;
    private final Context context;
    private int desktopWindowDragZoneHeight;
    private int desktopWindowDragZoneWidth;
    private int desktopWindowDropTargetPaddingLarge;
    private int desktopWindowDropTargetPaddingSmall;
    private int desktopWindowFromExpandedViewDragZoneHeight;
    private int desktopWindowFromExpandedViewDragZoneWidth;
    private int desktopWindowFromExpandedViewDragZoneYOffset;
    private final DesktopWindowModeChecker desktopWindowModeChecker;
    private final DeviceConfig deviceConfig;
    private int dismissDragZoneBottomMargin;
    private int dismissDragZoneRadius;
    private final Function2 dpToPxResolver;
    private float dropTargetCornerRadius;
    private int expandedViewDropTargetHeightLimit;
    private int expandedViewDropTargetPaddingHorizontal;
    private int expandedViewDropTargetWidth;
    private int fullScreenDragZoneHeight;
    private int fullScreenDragZoneWidth;
    private int fullScreenDropTargetPadding;
    private int hSplitFromExpandedViewDragZoneWidth;
    private int spacingBetweenExpandedViewAndBubble;
    private int spacingBetweenExpandedViewAndStatusBar;
    private int splitFromBubbleDragZoneHeight;
    private int splitFromBubbleDragZoneWidth;
    private final SplitScreenModeChecker splitScreenModeChecker;
    private int vSplitFromExpandedViewDragZoneHeightFoldShort;
    private int vSplitFromExpandedViewDragZoneHeightFoldTall;
    private int vSplitFromExpandedViewDragZoneHeightTablet;
    private int vSplitFromExpandedViewDragZoneWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BubbleBarPropertiesProvider {
        default int getBottomPadding() {
            return 0;
        }

        default int getBubbleBarTopFromScreenBottom() {
            return getBottomPadding() + getHeight();
        }

        default int getHeight() {
            return 0;
        }

        default int getWidth() {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface DesktopWindowModeChecker {
        boolean isSupported();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitScreenModeChecker {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class SplitScreenMode {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ SplitScreenMode[] $VALUES;
            public static final SplitScreenMode NONE = new SplitScreenMode("NONE", 0);
            public static final SplitScreenMode SPLIT_50_50 = new SplitScreenMode("SPLIT_50_50", 1);
            public static final SplitScreenMode SPLIT_10_90 = new SplitScreenMode("SPLIT_10_90", 2);
            public static final SplitScreenMode SPLIT_90_10 = new SplitScreenMode("SPLIT_90_10", 3);
            public static final SplitScreenMode UNSUPPORTED = new SplitScreenMode("UNSUPPORTED", 4);

            private static final /* synthetic */ SplitScreenMode[] $values() {
                return new SplitScreenMode[]{NONE, SPLIT_50_50, SPLIT_10_90, SPLIT_90_10, UNSUPPORTED};
            }

            static {
                SplitScreenMode[] splitScreenModeArr$values = $values();
                $VALUES = splitScreenModeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(splitScreenModeArr$values);
            }

            private SplitScreenMode(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static SplitScreenMode valueOf(String str) {
                return (SplitScreenMode) Enum.valueOf(SplitScreenMode.class, str);
            }

            public static SplitScreenMode[] values() {
                return (SplitScreenMode[]) $VALUES.clone();
            }
        }

        SplitScreenMode getSplitScreenMode();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SplitScreenModeChecker.SplitScreenMode.values().length];
            try {
                iArr[SplitScreenModeChecker.SplitScreenMode.UNSUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SplitScreenModeChecker.SplitScreenMode.SPLIT_50_50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SplitScreenModeChecker.SplitScreenMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SplitScreenModeChecker.SplitScreenMode.SPLIT_90_10.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SplitScreenModeChecker.SplitScreenMode.SPLIT_10_90.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ DragZoneFactory(Context context, DeviceConfig deviceConfig, SplitScreenModeChecker splitScreenModeChecker, DesktopWindowModeChecker desktopWindowModeChecker, BubbleBarPropertiesProvider bubbleBarPropertiesProvider, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, deviceConfig, splitScreenModeChecker, desktopWindowModeChecker, bubbleBarPropertiesProvider, (i & 32) != 0 ? new DragZoneFactory$$ExternalSyntheticLambda0() : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$0(int i, Context context) {
        return (int) RowView$$ExternalSyntheticOutline0.m(context, 1, i);
    }

    private final List<DragZone> createBubbleCornerDragZones(boolean z, boolean z2) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Bubble[]{new DragZone.Bubble.Left(new DragZone.Bounds.RectZone(getBubbleBarDropRect(true)), z ? getExpandedViewDropTargetLeft() : null, z2 ? getBubbleBarDropTargetLeft() : null), new DragZone.Bubble.Right(new DragZone.Bounds.RectZone(getBubbleBarDropRect(false)), z ? getExpandedViewDropTargetRight() : null, z2 ? getBubbleBarDropTargetRight() : null)});
    }

    public static /* synthetic */ List createBubbleCornerDragZones$default(DragZoneFactory dragZoneFactory, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return dragZoneFactory.createBubbleCornerDragZones(z, z2);
    }

    private final List<DragZone> createBubbleHalfScreenDragZones(boolean z) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Bubble[]{new DragZone.Bubble.Left(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right / 2, getWindowBounds().bottom)), z ? getBubbleBarDropTargetLeft() : getExpandedViewDropTargetLeft(), null, 4, null), new DragZone.Bubble.Right(new DragZone.Bounds.RectZone(new Rect(getWindowBounds().right / 2, 0, getWindowBounds().right, getWindowBounds().bottom)), z ? getBubbleBarDropTargetRight() : getExpandedViewDropTargetRight(), null, 4, null)});
    }

    private final DragZone createDesktopWindowDragZoneForBubble() {
        DragZone.Bounds.RectZone rectZone;
        if (this.deviceConfig.isLandscape()) {
            rectZone = new DragZone.Bounds.RectZone(new Rect((getWindowBounds().right / 2) - (this.desktopWindowDragZoneWidth / 2), (getWindowBounds().bottom / 2) - (this.desktopWindowDragZoneHeight / 2), (this.desktopWindowDragZoneWidth / 2) + (getWindowBounds().right / 2), (this.desktopWindowDragZoneHeight / 2) + (getWindowBounds().bottom / 2)));
        } else {
            rectZone = new DragZone.Bounds.RectZone(new Rect(0, (getWindowBounds().bottom / 2) - (this.desktopWindowDragZoneHeight / 2), getWindowBounds().right, (this.desktopWindowDragZoneHeight / 2) + (getWindowBounds().bottom / 2)));
        }
        return new DragZone.DesktopWindow(rectZone, getDesktopWindowDropTarget(), null, 4, null);
    }

    private final DragZone createDesktopWindowDragZoneForExpandedView() {
        return new DragZone.DesktopWindow(new DragZone.Bounds.RectZone(new Rect((getWindowBounds().right / 2) - (this.desktopWindowFromExpandedViewDragZoneWidth / 2), ((getWindowBounds().bottom / 2) - (this.desktopWindowFromExpandedViewDragZoneHeight / 2)) - this.desktopWindowFromExpandedViewDragZoneYOffset, (this.desktopWindowFromExpandedViewDragZoneWidth / 2) + (getWindowBounds().right / 2), ((this.desktopWindowFromExpandedViewDragZoneHeight / 2) + (getWindowBounds().bottom / 2)) - this.desktopWindowFromExpandedViewDragZoneYOffset)), getDesktopWindowDropTarget(), null, 4, null);
    }

    private final DragZone createDismissDragZone() {
        int i = getWindowBounds().right / 2;
        int i2 = getWindowBounds().bottom - this.dismissDragZoneBottomMargin;
        int i3 = this.dismissDragZoneRadius;
        return new DragZone.Dismiss(new DragZone.Bounds.CircleZone(i, i2 - i3, i3));
    }

    private final DragZone createFullScreenDragZone() {
        return new DragZone.FullScreen(new DragZone.Bounds.RectZone(new Rect((getWindowBounds().right / 2) - (this.fullScreenDragZoneWidth / 2), 0, (this.fullScreenDragZoneWidth / 2) + (getWindowBounds().right / 2), this.fullScreenDragZoneHeight)), getFullScreenDropTarget(), null, 4, null);
    }

    private final List<DragZone> createHorizontalSplitDragZonesForExpandedView() {
        if (this.splitScreenModeChecker.getSplitScreenMode() == SplitScreenModeChecker.SplitScreenMode.UNSUPPORTED) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int i = (getWindowBounds().bottom - this.dismissDragZoneBottomMargin) - (this.dismissDragZoneRadius * 2);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Left(new DragZone.Bounds.RectZone(new Rect(0, 0, this.hSplitFromExpandedViewDragZoneWidth, i))), new DragZone.Split.Right(new DragZone.Bounds.RectZone(new Rect(getWindowBounds().right - this.hSplitFromExpandedViewDragZoneWidth, 0, getWindowBounds().right, i)))});
    }

    private final List<DragZone> createSplitScreenDragZonesForBubble() {
        boolean zIsSmallTablet = this.deviceConfig.isSmallTablet();
        boolean zIsLandscape = this.deviceConfig.isLandscape();
        SplitScreenModeChecker splitScreenModeChecker = this.splitScreenModeChecker;
        if (zIsSmallTablet == zIsLandscape) {
            int i = WhenMappings.$EnumSwitchMapping$0[splitScreenModeChecker.getSplitScreenMode().ordinal()];
            if (i == 1) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (i == 2 || i == 3) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right, getWindowBounds().bottom / 2))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(0, getWindowBounds().bottom / 2, getWindowBounds().right, getWindowBounds().bottom)))});
            }
            if (i == 4) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right, getWindowBounds().bottom - this.splitFromBubbleDragZoneHeight))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(0, getWindowBounds().bottom - this.splitFromBubbleDragZoneHeight, getWindowBounds().right, getWindowBounds().bottom)))});
            }
            if (i == 5) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right, this.splitFromBubbleDragZoneHeight))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(0, this.splitFromBubbleDragZoneHeight, getWindowBounds().right, getWindowBounds().bottom)))});
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[splitScreenModeChecker.getSplitScreenMode().ordinal()];
        if (i2 == 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i2 == 2 || i2 == 3) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Left(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right / 2, getWindowBounds().bottom))), new DragZone.Split.Right(new DragZone.Bounds.RectZone(new Rect(getWindowBounds().right / 2, 0, getWindowBounds().right, getWindowBounds().bottom)))});
        }
        if (i2 == 4) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Left(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right - this.splitFromBubbleDragZoneWidth, getWindowBounds().bottom))), new DragZone.Split.Right(new DragZone.Bounds.RectZone(new Rect(getWindowBounds().right - this.splitFromBubbleDragZoneWidth, 0, getWindowBounds().right, getWindowBounds().bottom)))});
        }
        if (i2 == 5) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Left(new DragZone.Bounds.RectZone(new Rect(0, 0, this.splitFromBubbleDragZoneWidth, getWindowBounds().bottom))), new DragZone.Split.Right(new DragZone.Bounds.RectZone(new Rect(this.splitFromBubbleDragZoneWidth, 0, getWindowBounds().right, getWindowBounds().bottom)))});
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    private final List<DragZone> createSplitScreenDragZonesForExpandedViewOnFoldable() {
        if (!this.deviceConfig.isLandscape()) {
            return createHorizontalSplitDragZonesForExpandedView();
        }
        int i = (getWindowBounds().right / 2) - (this.fullScreenDragZoneWidth / 2);
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.splitScreenModeChecker.getSplitScreenMode().ordinal()];
        if (i2 == 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i2 == 2 || i2 == 3) {
            int i3 = this.fullScreenDragZoneHeight;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(i, i3, this.fullScreenDragZoneWidth + i, this.vSplitFromExpandedViewDragZoneHeightFoldTall + i3))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(i, getWindowBounds().bottom / 2, this.fullScreenDragZoneWidth + i, (getWindowBounds().bottom / 2) + this.vSplitFromExpandedViewDragZoneHeightFoldTall)))});
        }
        if (i2 == 4) {
            int i4 = this.fullScreenDragZoneHeight;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(i, i4, this.fullScreenDragZoneWidth + i, this.vSplitFromExpandedViewDragZoneHeightFoldTall + i4))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(0, getWindowBounds().bottom - this.vSplitFromExpandedViewDragZoneHeightFoldShort, getWindowBounds().right, getWindowBounds().bottom)))});
        }
        if (i2 != 5) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        DragZone.Split.Top top = new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(0, 0, getWindowBounds().right, this.vSplitFromExpandedViewDragZoneHeightFoldShort)));
        int i5 = this.vSplitFromExpandedViewDragZoneHeightFoldShort;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{top, new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(i, i5, this.fullScreenDragZoneWidth + i, this.vSplitFromExpandedViewDragZoneHeightFoldTall + i5)))});
    }

    private final List<DragZone> createSplitScreenDragZonesForExpandedViewOnTablet() {
        if (this.deviceConfig.isLandscape()) {
            return createHorizontalSplitDragZonesForExpandedView();
        }
        int i = getWindowBounds().right / 2;
        int i2 = this.vSplitFromExpandedViewDragZoneWidth;
        int i3 = i - (i2 / 2);
        int i4 = i2 + i3;
        int i5 = (getWindowBounds().bottom - this.dismissDragZoneBottomMargin) - (this.dismissDragZoneRadius * 2);
        int i6 = this.fullScreenDragZoneHeight;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DragZone.Split[]{new DragZone.Split.Top(new DragZone.Bounds.RectZone(new Rect(i3, i6, i4, this.vSplitFromExpandedViewDragZoneHeightTablet + i6))), new DragZone.Split.Bottom(new DragZone.Bounds.RectZone(new Rect(i3, i5 - this.vSplitFromExpandedViewDragZoneHeightTablet, i4, i5)))});
    }

    private final int dpToPx(int i) {
        return ((Number) this.dpToPxResolver.invoke(Integer.valueOf(i), this.context)).intValue();
    }

    private final DragZone.DropTargetRect getBubbleBarDropTargetLeft() {
        return new DragZone.DropTargetRect(new Rect(this.bubbleBarDropTargetPaddingHorizontal, (getWindowBounds().bottom - this.bubbleBarPropertiesProvider.getBottomPadding()) - this.bubbleBarPropertiesProvider.getHeight(), this.bubbleBarPropertiesProvider.getWidth() + this.bubbleBarDropTargetPaddingHorizontal, getWindowBounds().bottom - this.bubbleBarPropertiesProvider.getBottomPadding()), r0.height() / 2.0f);
    }

    private final DragZone.DropTargetRect getBubbleBarDropTargetRight() {
        return new DragZone.DropTargetRect(new Rect((getWindowBounds().right - this.bubbleBarDropTargetPaddingHorizontal) - this.bubbleBarPropertiesProvider.getWidth(), (getWindowBounds().bottom - this.bubbleBarPropertiesProvider.getBottomPadding()) - this.bubbleBarPropertiesProvider.getHeight(), getWindowBounds().right - this.bubbleBarDropTargetPaddingHorizontal, getWindowBounds().bottom - this.bubbleBarPropertiesProvider.getBottomPadding()), r0.height() / 2.0f);
    }

    private final DragZone.DropTargetRect getDesktopWindowDropTarget() {
        Rect rect = new Rect(getWindowBounds());
        if (this.deviceConfig.isLandscape()) {
            rect.inset(this.desktopWindowDropTargetPaddingLarge, this.desktopWindowDropTargetPaddingSmall);
        } else {
            rect.inset(this.desktopWindowDropTargetPaddingSmall, this.desktopWindowDropTargetPaddingLarge);
        }
        return new DragZone.DropTargetRect(rect, this.dropTargetCornerRadius);
    }

    private final int getExpandedViewDropTargetHeight() {
        return Math.min(this.expandedViewDropTargetHeightLimit, ((getWindowBounds().height() - getExpandedViewDropTargetPaddingBottom()) - this.deviceConfig.getInsets().top) - this.spacingBetweenExpandedViewAndStatusBar);
    }

    private final DragZone.DropTargetRect getExpandedViewDropTargetLeft() {
        return new DragZone.DropTargetRect(new Rect(this.expandedViewDropTargetPaddingHorizontal, (getWindowBounds().bottom - getExpandedViewDropTargetPaddingBottom()) - getExpandedViewDropTargetHeight(), this.expandedViewDropTargetWidth + this.expandedViewDropTargetPaddingHorizontal, getWindowBounds().bottom - getExpandedViewDropTargetPaddingBottom()), this.dropTargetCornerRadius);
    }

    private final int getExpandedViewDropTargetPaddingBottom() {
        return this.bubbleBarPropertiesProvider.getBubbleBarTopFromScreenBottom() + this.spacingBetweenExpandedViewAndBubble;
    }

    private final DragZone.DropTargetRect getExpandedViewDropTargetRight() {
        return new DragZone.DropTargetRect(new Rect((getWindowBounds().right - this.expandedViewDropTargetPaddingHorizontal) - this.expandedViewDropTargetWidth, (getWindowBounds().bottom - getExpandedViewDropTargetPaddingBottom()) - getExpandedViewDropTargetHeight(), getWindowBounds().right - this.expandedViewDropTargetPaddingHorizontal, getWindowBounds().bottom - getExpandedViewDropTargetPaddingBottom()), this.dropTargetCornerRadius);
    }

    private final DragZone.DropTargetRect getFullScreenDropTarget() {
        Rect rect = new Rect(getWindowBounds());
        int i = this.fullScreenDropTargetPadding;
        rect.inset(i, i);
        return new DragZone.DropTargetRect(rect, this.dropTargetCornerRadius);
    }

    private final Rect getWindowBounds() {
        return this.deviceConfig.getWindowBounds();
    }

    private final int resolveDimension(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    private final boolean shouldShowDesktopWindowDragZones() {
        return !this.deviceConfig.isSmallTablet() && this.desktopWindowModeChecker.isSupported();
    }

    public final List<DragZone> createSortedDragZones(DraggedObject draggedObject) {
        ArrayList arrayList = new ArrayList();
        if (draggedObject instanceof DraggedObject.BubbleBar) {
            arrayList.add(createDismissDragZone());
            arrayList.addAll(createBubbleHalfScreenDragZones(true));
            return arrayList;
        }
        if (draggedObject instanceof DraggedObject.Bubble) {
            arrayList.add(createDismissDragZone());
            arrayList.addAll(createBubbleCornerDragZones$default(this, false, false, 3, null));
            if (BubbleFlagHelper.enableBubbleToFullscreen()) {
                arrayList.add(createFullScreenDragZone());
            }
            if (shouldShowDesktopWindowDragZones()) {
                arrayList.add(createDesktopWindowDragZoneForBubble());
            }
            arrayList.addAll(createSplitScreenDragZonesForBubble());
            return arrayList;
        }
        if (!(draggedObject instanceof DraggedObject.ExpandedView)) {
            if (!(draggedObject instanceof DraggedObject.LauncherIcon)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            DraggedObject.LauncherIcon launcherIcon = (DraggedObject.LauncherIcon) draggedObject;
            arrayList.addAll(createBubbleCornerDragZones(launcherIcon.getShowExpandedViewDropTarget(), launcherIcon.getShowBubbleBarPillowDropTarget()));
            return arrayList;
        }
        arrayList.add(createDismissDragZone());
        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
            arrayList.add(createFullScreenDragZone());
        }
        if (shouldShowDesktopWindowDragZones()) {
            arrayList.add(createDesktopWindowDragZoneForExpandedView());
        }
        if (this.deviceConfig.isSmallTablet()) {
            arrayList.addAll(createSplitScreenDragZonesForExpandedViewOnFoldable());
        } else {
            arrayList.addAll(createSplitScreenDragZonesForExpandedViewOnTablet());
        }
        arrayList.addAll(createBubbleHalfScreenDragZones(false));
        return arrayList;
    }

    public final Rect getBubbleBarDropRect(boolean z) {
        int i = this.deviceConfig.isSmallTablet() ? this.bubbleDragZoneFoldableSize : this.bubbleDragZoneTabletSize;
        int i2 = z ? 0 : getWindowBounds().right - i;
        int i3 = getWindowBounds().bottom - i;
        if (!z) {
            i = getWindowBounds().right;
        }
        return new Rect(i2, i3, i, getWindowBounds().bottom);
    }

    public final void onConfigurationUpdated() {
        this.dismissDragZoneRadius = dpToPx(96);
        this.dismissDragZoneBottomMargin = dpToPx(12);
        this.bubbleDragZoneTabletSize = dpToPx(200);
        this.bubbleDragZoneFoldableSize = dpToPx(ThemeUtilsKt.OPACITY_55);
        this.fullScreenDragZoneWidth = dpToPx(512);
        this.fullScreenDragZoneHeight = dpToPx(44);
        this.desktopWindowDragZoneWidth = dpToPx(880);
        this.desktopWindowDragZoneHeight = dpToPx(300);
        this.desktopWindowFromExpandedViewDragZoneWidth = dpToPx(200);
        this.desktopWindowFromExpandedViewDragZoneHeight = dpToPx(350);
        this.desktopWindowFromExpandedViewDragZoneYOffset = dpToPx(25);
        this.splitFromBubbleDragZoneHeight = dpToPx(100);
        this.splitFromBubbleDragZoneWidth = dpToPx(60);
        this.hSplitFromExpandedViewDragZoneWidth = dpToPx(60);
        this.vSplitFromExpandedViewDragZoneWidth = dpToPx(200);
        this.vSplitFromExpandedViewDragZoneHeightTablet = dpToPx(285);
        this.vSplitFromExpandedViewDragZoneHeightFoldTall = dpToPx(150);
        this.vSplitFromExpandedViewDragZoneHeightFoldShort = dpToPx(100);
        this.fullScreenDropTargetPadding = dpToPx(20);
        this.desktopWindowDropTargetPaddingSmall = dpToPx(100);
        this.desktopWindowDropTargetPaddingLarge = dpToPx(AFConstants.DEVICE_BOND_STATE_NONE);
        this.expandedViewDropTargetWidth = dpToPx(330);
        this.expandedViewDropTargetPaddingHorizontal = dpToPx(24);
        this.bubbleBarDropTargetPaddingHorizontal = dpToPx(24);
        this.spacingBetweenExpandedViewAndBubble = dpToPx(32);
        this.dropTargetCornerRadius = dpToPx(28);
        this.spacingBetweenExpandedViewAndStatusBar = dpToPx(60);
        this.expandedViewDropTargetHeightLimit = dpToPx(this.deviceConfig.isSmallTablet() ? EXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_SMALL_TABLET_DP : EXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_TABLET_DP);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getEXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_SMALL_TABLET_DP$annotations() {
        }

        public static /* synthetic */ void getEXPANDED_VIEW_DROP_TARGET_HEIGHT_LIMIT_TABLET_DP$annotations() {
        }

        private Companion() {
        }
    }

    public DragZoneFactory(Context context, DeviceConfig deviceConfig, SplitScreenModeChecker splitScreenModeChecker, DesktopWindowModeChecker desktopWindowModeChecker, BubbleBarPropertiesProvider bubbleBarPropertiesProvider, Function2 function2) {
        this.context = context;
        this.deviceConfig = deviceConfig;
        this.splitScreenModeChecker = splitScreenModeChecker;
        this.desktopWindowModeChecker = desktopWindowModeChecker;
        this.bubbleBarPropertiesProvider = bubbleBarPropertiesProvider;
        this.dpToPxResolver = function2;
        onConfigurationUpdated();
    }

    public DragZoneFactory(Context context, DeviceConfig deviceConfig, SplitScreenModeChecker splitScreenModeChecker, DesktopWindowModeChecker desktopWindowModeChecker, BubbleBarPropertiesProvider bubbleBarPropertiesProvider) {
        this(context, deviceConfig, splitScreenModeChecker, desktopWindowModeChecker, bubbleBarPropertiesProvider, null, 32, null);
    }
}
