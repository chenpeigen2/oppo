package com.oplus.keyguard.covermanager;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.AttributeSet;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCoverNotificationView extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCoverNotificationView";
    private IconDrawableFactory mIconDrawableFactory;
    private ArrayList<String> mIconPkgList;
    private HashMap<String, StatusBarNotification> mIconPkgMap;
    private ImageView mNotificationIconImgMore;
    private final CoroutineScope mainScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCoverNotificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIconPkgList = new ArrayList<>();
        this.mIconPkgMap = new HashMap<>();
        this.mainScope = CoroutineScopeKt.MainScope();
        this.mIconDrawableFactory = IconDrawableFactory.newInstance(context);
    }

    public final void notifyNotificationChanged(ArrayList<PipelineEntry> arrayList) {
        ImageView imageView;
        NotificationEntry representativeEntry;
        StatusBarNotification sbn;
        String packageName;
        this.mIconPkgMap.clear();
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PipelineEntry pipelineEntry = arrayList.get(i);
            i++;
            PipelineEntry pipelineEntry2 = pipelineEntry;
            String packageName2 = "";
            if (pipelineEntry2 instanceof GroupEntry) {
                NotificationEntry summary = ((GroupEntry) pipelineEntry2).getSummary();
                if (summary != null && (sbn = summary.getSbn()) != null && (packageName = sbn.getPackageName()) != null) {
                    packageName2 = packageName;
                }
            } else if (pipelineEntry2 instanceof NotificationEntry) {
                packageName2 = ((NotificationEntry) pipelineEntry2).getSbn().getPackageName();
            }
            if (!arrayList2.contains(packageName2)) {
                arrayList2.add(packageName2);
                HashMap<String, StatusBarNotification> map = this.mIconPkgMap;
                ListEntry listEntryAsListEntry = pipelineEntry2.asListEntry();
                map.put(packageName2, (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) ? null : representativeEntry.getSbn());
            }
            if (arrayList2.size() > 5) {
                break;
            }
        }
        if (this.mIconPkgList.size() == arrayList2.size()) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!arrayList2.get(i2).equals(this.mIconPkgList.get(i2))) {
                    this.mIconPkgList = arrayList2;
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusCoverNotificationView-->isNeedUpdateNotification do not update");
                return;
            }
            return;
        }
        this.mIconPkgList = arrayList2;
        int size3 = this.mIconPkgList.size();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(size3, "updateNotificationIcons size: ", "OplusCoverNotificationView-->", "SystemUi--Keyguard");
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setVisibility(8);
            }
        }
        if (this.mIconPkgList.size() == 0) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        int iMin = Math.min(size3, 5);
        for (int i4 = 0; i4 < iMin; i4++) {
            View childAt2 = getChildAt(i4);
            if (childAt2 instanceof ImageView) {
                ((ImageView) childAt2).setVisibility(0);
                BuildersKt.launch$default(this.mainScope, null, null, new OplusCoverNotificationView$updateNotificationIconDrawable$1(this, i4, childAt2, null), 3);
            }
        }
        if (size3 <= 5 || (imageView = this.mNotificationIconImgMore) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mNotificationIconImgMore = (ImageView) findViewById(R.id.icon_notification_more);
    }
}
