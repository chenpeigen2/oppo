package com.android.wm.shell.draganddrop;

import android.content.Context;
import android.view.DragEvent;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class DragLayoutExt {
    private static final String TAG = "com.android.wm.shell.draganddrop.DragLayoutExt";
    private Context mContext;
    private DragLayout mDragLayout;
    private DropZoneView mDropZoneView1;
    private DropZoneView mDropZoneView2;
    private SplitDragPolicy mPolicy;
    private DragAndDropPolicyExt mPolicyExt;
    private SplitScreenController mSplitScreenController;

    public void init(SplitDragPolicy splitDragPolicy, SplitScreenController splitScreenController, Context context, DragLayout dragLayout, DropZoneView dropZoneView, DropZoneView dropZoneView2) {
        this.mPolicy = splitDragPolicy;
        this.mPolicyExt = splitDragPolicy.getExtImpl();
        this.mContext = context;
        this.mDragLayout = dragLayout;
        this.mSplitScreenController = splitScreenController;
        this.mDropZoneView1 = dropZoneView;
        this.mDropZoneView2 = dropZoneView2;
    }

    public boolean isInPocketStudioMode(DragEvent dragEvent) {
        if (!ReflectionHelper.FlexibleWindowManager_isSupportPocketStudio(this.mContext)) {
            return false;
        }
        DragAndDropPolicyExt dragAndDropPolicyExt = this.mPolicyExt;
        if ((dragAndDropPolicyExt == null || !dragAndDropPolicyExt.isSupportApkCalled(dragEvent)) && DragUtils.getLaunchIntent(dragEvent) == null) {
            return false;
        }
        LogUtil.d(TAG, "PocketStudio mode");
        return true;
    }
}
