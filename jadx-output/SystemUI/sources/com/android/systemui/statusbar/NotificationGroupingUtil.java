package com.android.systemui.statusbar;

import android.R;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.util.NotificationGroupingUtilExImpl;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationGroupingUtil {
    public static final AppNameComparator APP_NAME_COMPARATOR;
    public static final AnonymousClass1 BADGE_COMPARATOR = new AnonymousClass1(1);
    private static final DataExtractor ICON_EXTRACTOR;
    public static final AnonymousClass1 TEXT_VIEW_COMPARATOR;
    public static final AnonymousClass1 VISIBILITY_APPLICATOR = null;
    public final HashSet mDividers;
    public final ArrayList mProcessors;
    public final ExpandableNotificationRow mRow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationGroupingUtil$1, reason: invalid class name */
    public class AnonymousClass1 implements DataExtractor, ViewComparator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public boolean isEmpty(View view) {
            switch (this.$r8$classId) {
                case 1:
                    return (view instanceof ImageView) && ((ImageView) view).getDrawable() == null;
                default:
                    return TextUtils.isEmpty(((TextView) view).getText());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationGroupingUtil$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 extends IconComparator {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class AppNameComparator extends AnonymousClass1 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    interface DataExtractor {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IconComparator implements ViewComparator {
        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public final boolean isEmpty(View view) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Processor {
        public final ViewComparator mComparator;
        public final DataExtractor mExtractor;
        public final int mId;

        public Processor(int i, DataExtractor dataExtractor, ViewComparator viewComparator) {
            this.mId = i;
            this.mExtractor = dataExtractor;
            this.mComparator = viewComparator;
        }

        public final void applyToView(View view) {
            View viewFindViewById;
            if (view == null || (viewFindViewById = view.findViewById(this.mId)) == null || this.mComparator.isEmpty(viewFindViewById)) {
                return;
            }
            viewFindViewById.setVisibility(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ViewComparator {
        boolean isEmpty(View view);
    }

    static {
        int i = 2;
        TEXT_VIEW_COMPARATOR = new AnonymousClass1(i);
        APP_NAME_COMPARATOR = new AppNameComparator(i);
        new AnonymousClass1(3);
        ICON_EXTRACTOR = new AnonymousClass1(0);
    }

    public NotificationGroupingUtil(ExpandableNotificationRow expandableNotificationRow) {
        ArrayList arrayList = new ArrayList();
        this.mProcessors = arrayList;
        HashSet hashSet = new HashSet();
        this.mDividers = hashSet;
        this.mRow = expandableNotificationRow;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        new AnonymousClass2();
        NotificationGroupingUtilEx notificationGroupingUtilEx = (NotificationGroupingUtilEx) DependencyEx.sDependency.createNewInstance(NotificationGroupingUtilEx.class);
        notificationGroupingUtilEx.getClass();
        if (!(notificationGroupingUtilEx instanceof NotificationGroupingUtilExImpl)) {
            arrayList.add(new Processor(R.id.icon, ICON_EXTRACTOR, anonymousClass2));
        }
        arrayList.add(new Processor(R.id.setup, null, BADGE_COMPARATOR));
        arrayList.add(new Processor(R.id.centerInside, null, APP_NAME_COMPARATOR));
        arrayList.add(new Processor(R.id.keyguard, null, TEXT_VIEW_COMPARATOR));
        hashSet.add(Integer.valueOf(R.id.center_horizontal));
        hashSet.add(Integer.valueOf(R.id.keyguard_click_area));
        hashSet.add(Integer.valueOf(R.id.knownSigner));
        hashSet.add(Integer.valueOf(R.id.zoom_fit_page));
    }

    public final void sanitizeTopLine(ViewGroup viewGroup, ExpandableNotificationRow expandableNotificationRow) {
        View childAt;
        boolean z;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        View viewFindViewById = expandableNotificationRow.getNotificationViewWrapper().mView.findViewById(R.id.zoomControls);
        for (int i = 0; i < childCount; i++) {
            View childAt2 = viewGroup.getChildAt(i);
            if ((childAt2 instanceof TextView) && childAt2.getVisibility() != 8 && !this.mDividers.contains(Integer.valueOf(childAt2.getId())) && childAt2 != viewFindViewById) {
                break;
            }
        }
        int i2 = !CommercialBlackListManager.getInstance(this.mRow.getContext()).isInBlackList(expandableNotificationRow.getEntry().getSbn()) ? 0 : 8;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i2);
        }
        View view = null;
        int i3 = 0;
        while (i3 < childCount) {
            View childAt3 = viewGroup.getChildAt(i3);
            if (this.mDividers.contains(Integer.valueOf(childAt3.getId()))) {
                while (true) {
                    i3++;
                    if (i3 >= childCount) {
                        break;
                    }
                    childAt = viewGroup.getChildAt(i3);
                    if (this.mDividers.contains(Integer.valueOf(childAt.getId()))) {
                        i3--;
                        break;
                    } else if (childAt.getVisibility() != 8 && (childAt instanceof TextView)) {
                        z = view != null;
                    }
                }
                childAt = view;
                childAt3.setVisibility(z ? 0 : 8);
                view = childAt;
            } else if (childAt3.getVisibility() != 8 && (childAt3 instanceof TextView)) {
                view = childAt3;
            }
            i3++;
        }
    }

    public boolean showsTime(ExpandableNotificationRow expandableNotificationRow) {
        StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter() != null ? expandableNotificationRow.getEntryAdapter().getSbn() : null;
        return sbn != null && sbn.getNotification().showsTime();
    }
}
