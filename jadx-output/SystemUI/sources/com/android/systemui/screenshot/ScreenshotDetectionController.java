package com.android.systemui.screenshot;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.view.IWindowManager;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotDetectionController {
    private final PackageManager packageManager;
    private final IWindowManager windowManager;

    public ScreenshotDetectionController(IWindowManager iWindowManager, PackageManager packageManager) {
        this.windowManager = iWindowManager;
        this.packageManager = packageManager;
    }

    public final List<CharSequence> maybeNotifyOfScreenshot(ScreenshotData screenshotData) {
        if (screenshotData.getSource() == 3) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List listNotifyScreenshotListeners = this.windowManager.notifyScreenshotListeners(0);
        listNotifyScreenshotListeners.getClass();
        List list = listNotifyScreenshotListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.packageManager.getActivityInfo((ComponentName) it.next(), PackageManager.ComponentInfoFlags.of(4194816L)).loadLabel(this.packageManager));
        }
        return arrayList;
    }

    public final void populateView(ViewGroup viewGroup, List<? extends CharSequence> list) {
        list.isEmpty();
        TextView textView = (TextView) viewGroup.requireViewById(R.id.screenshot_detection_notice_text);
        if (list.size() == 1) {
            textView.setText(viewGroup.getResources().getString(R.string.screenshot_detected_template, list.get(0)));
        } else {
            textView.setText(viewGroup.getResources().getString(R.string.screenshot_detected_multiple_template, list.get(0)));
        }
    }
}
