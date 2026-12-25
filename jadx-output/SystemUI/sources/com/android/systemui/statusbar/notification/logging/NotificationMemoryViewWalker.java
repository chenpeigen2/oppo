package com.android.systemui.statusbar.notification.logging;

import android.R;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMemoryViewWalker {
    public static final NotificationMemoryViewWalker INSTANCE = new NotificationMemoryViewWalker();
    private static final String TAG = "NotificationMemory";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UsageBuilder {
        public int customViews;
        public int largeIcon;
        public int smallIcon;
        public int softwareBitmaps;
        public int style;
        public int systemIcons;

        public final UsageBuilder addCustomViews(int i) {
            this.customViews += i;
            return this;
        }

        public final UsageBuilder addLargeIcon(int i) {
            this.largeIcon += i;
            return this;
        }

        public final UsageBuilder addSmallIcon(int i) {
            this.smallIcon += i;
            return this;
        }

        public final UsageBuilder addSoftwareBitmapPenalty(int i) {
            this.softwareBitmaps += i;
            return this;
        }

        public final UsageBuilder addStyle(int i) {
            this.style += i;
            return this;
        }

        public final UsageBuilder addSystem(int i) {
            this.systemIcons += i;
            return this;
        }

        public final NotificationViewUsage build(ViewType viewType) {
            return new NotificationViewUsage(viewType, this.smallIcon, this.largeIcon, this.systemIcons, this.style, this.customViews, this.softwareBitmaps);
        }
    }

    public static void computeViewHierarchyUse(ViewGroup viewGroup, UsageBuilder usageBuilder, HashSet hashSet) {
        ImageView imageView;
        Drawable drawable;
        Bitmap bitmap;
        for (View view : ConvenienceExtensionsKt.getChildren(viewGroup)) {
            if (view instanceof ViewGroup) {
                computeViewHierarchyUse((ViewGroup) view, usageBuilder, hashSet);
            } else {
                view.getClass();
                if ((view instanceof ImageView) && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
                    int iIdentityHashCode = System.identityHashCode(drawable);
                    if (!hashSet.contains(Integer.valueOf(iIdentityHashCode))) {
                        boolean z = drawable instanceof BitmapDrawable;
                        int allocationByteCount = 0;
                        if (z && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                            int iIdentityHashCode2 = System.identityHashCode(bitmap);
                            if (!hashSet.contains(Integer.valueOf(iIdentityHashCode2))) {
                                hashSet.add(Integer.valueOf(iIdentityHashCode2));
                                allocationByteCount = bitmap.getAllocationByteCount();
                            }
                        }
                        switch (imageView.getId()) {
                            case R.id.icon:
                            case R.id.fill_horizontal:
                            case R.id.new_app_description:
                                usageBuilder.addSmallIcon(allocationByteCount);
                                break;
                            case R.id.autofill_save_title:
                            case R.id.hardRestricted:
                            case R.id.search_bar:
                            case R.id.smallestScreenSize:
                                usageBuilder.addSystem(allocationByteCount);
                                break;
                            case R.id.content_preview_image_1_large:
                                usageBuilder.addStyle(allocationByteCount);
                                break;
                            case R.id.stateHidden:
                                usageBuilder.addLargeIcon(allocationByteCount);
                                break;
                            default:
                                if (Log.isLoggable(TAG, 3)) {
                                    Fragment$5$$ExternalSyntheticOutline0.m("Custom view: ", view.getId() == -1 ? "no-id" : view.getResources().getResourceName(view.getId()), TAG);
                                }
                                usageBuilder.addCustomViews(allocationByteCount);
                                break;
                        }
                        if (z) {
                            Bitmap bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                            if ((bitmap2 != null ? bitmap2.getConfig() : null) != Bitmap.Config.HARDWARE) {
                                usageBuilder.addSoftwareBitmapPenalty(allocationByteCount);
                            }
                        }
                        hashSet.add(Integer.valueOf(iIdentityHashCode));
                    }
                }
            }
        }
    }

    public static /* synthetic */ NotificationViewUsage getViewUsage$default(ViewType viewType, View[] viewArr) {
        return getViewUsage(viewType, viewArr, new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageBuilder getViewUsage$lambda$0() {
        return new UsageBuilder();
    }

    public final List<NotificationViewUsage> getViewUsage(ExpandableNotificationRow expandableNotificationRow) {
        if (expandableNotificationRow == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ViewType viewType = ViewType.PRIVATE_EXPANDED_VIEW;
        View[] viewArr = new View[1];
        NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
        viewArr[0] = privateLayout != null ? privateLayout.getExpandedChild() : null;
        NotificationViewUsage viewUsage$default = getViewUsage$default(viewType, viewArr);
        ViewType viewType2 = ViewType.PRIVATE_CONTRACTED_VIEW;
        View[] viewArr2 = new View[1];
        NotificationContentView privateLayout2 = expandableNotificationRow.getPrivateLayout();
        viewArr2[0] = privateLayout2 != null ? privateLayout2.getContractedChild() : null;
        NotificationViewUsage viewUsage$default2 = getViewUsage$default(viewType2, viewArr2);
        ViewType viewType3 = ViewType.PRIVATE_HEADS_UP_VIEW;
        View[] viewArr3 = new View[1];
        NotificationContentView privateLayout3 = expandableNotificationRow.getPrivateLayout();
        viewArr3[0] = privateLayout3 != null ? privateLayout3.getHeadsUpChild() : null;
        NotificationViewUsage viewUsage$default3 = getViewUsage$default(viewType3, viewArr3);
        ViewType viewType4 = ViewType.PUBLIC_VIEW;
        View[] viewArr4 = new View[3];
        NotificationContentView publicLayout = expandableNotificationRow.getPublicLayout();
        viewArr4[0] = publicLayout != null ? publicLayout.getExpandedChild() : null;
        NotificationContentView publicLayout2 = expandableNotificationRow.getPublicLayout();
        viewArr4[1] = publicLayout2 != null ? publicLayout2.getContractedChild() : null;
        NotificationContentView publicLayout3 = expandableNotificationRow.getPublicLayout();
        viewArr4[2] = publicLayout3 != null ? publicLayout3.getHeadsUpChild() : null;
        List<NotificationViewUsage> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.listOf((Object[]) new NotificationViewUsage[]{viewUsage$default, viewUsage$default2, viewUsage$default3, getViewUsage$default(viewType4, viewArr4)}));
        List<NotificationViewUsage> list = listFilterNotNull;
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        HashSet hashSet = new HashSet();
        ViewType viewType5 = ViewType.TOTAL;
        View[] viewArr5 = new View[6];
        NotificationContentView privateLayout4 = expandableNotificationRow.getPrivateLayout();
        viewArr5[0] = privateLayout4 != null ? privateLayout4.getExpandedChild() : null;
        NotificationContentView privateLayout5 = expandableNotificationRow.getPrivateLayout();
        viewArr5[1] = privateLayout5 != null ? privateLayout5.getContractedChild() : null;
        NotificationContentView privateLayout6 = expandableNotificationRow.getPrivateLayout();
        viewArr5[2] = privateLayout6 != null ? privateLayout6.getHeadsUpChild() : null;
        NotificationContentView publicLayout4 = expandableNotificationRow.getPublicLayout();
        viewArr5[3] = publicLayout4 != null ? publicLayout4.getExpandedChild() : null;
        NotificationContentView publicLayout5 = expandableNotificationRow.getPublicLayout();
        viewArr5[4] = publicLayout5 != null ? publicLayout5.getContractedChild() : null;
        NotificationContentView publicLayout6 = expandableNotificationRow.getPublicLayout();
        viewArr5[5] = publicLayout6 != null ? publicLayout6.getHeadsUpChild() : null;
        NotificationViewUsage viewUsage = getViewUsage(viewType5, viewArr5, hashSet);
        return viewUsage == null ? listFilterNotNull : CollectionsKt___CollectionsKt.plus((Collection<? extends NotificationViewUsage>) list, viewUsage);
    }

    public static NotificationViewUsage getViewUsage(ViewType viewType, View[] viewArr, HashSet hashSet) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new NotificationMemoryViewWalker$$ExternalSyntheticLambda0());
        int length = viewArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            View view = viewArr[i];
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                NotificationMemoryViewWalker notificationMemoryViewWalker = INSTANCE;
                UsageBuilder usageBuilder = (UsageBuilder) lazy.getValue();
                notificationMemoryViewWalker.getClass();
                computeViewHierarchyUse(viewGroup, usageBuilder, hashSet);
            }
            i++;
        }
        if (lazy.isInitialized()) {
            return ((UsageBuilder) lazy.getValue()).build(viewType);
        }
        return null;
    }
}
