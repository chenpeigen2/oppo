package com.android.systemui.screenshot.appclips;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.log.DebugLogger;
import com.android.systemui.screenshot.appclips.AppClipsViewModel;
import com.android.systemui.screenshot.appclips.InternalBacklinksData;
import com.android.systemui.screenshot.scroll.CropView;
import com.android.systemui.settings.UserTracker;
import com.google.common.util.concurrent.AbstractTransformFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AppClipsActivity extends ComponentActivity {
    public static final PackageManager.ApplicationInfoFlags APPLICATION_INFO_FLAGS = PackageManager.ApplicationInfoFlags.of(0);
    public TextView mBacklinksCrossProfileError;
    public TextView mBacklinksDataTextView;
    public CheckBox mBacklinksIncludeDataCheckBox;
    public String mCallingPackageName;
    public int mCallingPackageUid;
    public Button mCancel;
    public CropView mCropView;
    public View mLayout;
    public final PackageManager mPackageManager;
    public ImageView mPreview;
    public ResultReceiver mResultReceiver;
    public View mRoot;
    public Button mSave;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker mUserTracker;
    public AppClipsViewModel mViewModel;
    public final AppClipsViewModel.Factory mViewModelFactory;
    public final AnonymousClass1 mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.screenshot.appclips.AppClipsActivity.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (!AppClipsTrampolineActivity.ACTION_FINISH_FROM_TRAMPOLINE.equals(intent.getAction()) || AppClipsActivity.this.isFinishing()) {
                return;
            }
            AppClipsActivity appClipsActivity = AppClipsActivity.this;
            appClipsActivity.mResultReceiver = null;
            appClipsActivity.finish();
        }
    };
    public final IntentFilter mIntentFilter = new IntentFilter(AppClipsTrampolineActivity.ACTION_FINISH_FROM_TRAMPOLINE);

    public static void $r8$lambda$stcjMVf1JwQ0vVO3T941Qunv0VY(AppClipsActivity appClipsActivity, View view) {
        appClipsActivity.mSave.setEnabled(false);
        appClipsActivity.mCancel.setEnabled(false);
        if (view.getId() != R.id.save) {
            appClipsActivity.setErrorThenFinish(2);
            return;
        }
        Drawable drawable = appClipsActivity.mPreview.getDrawable();
        if (drawable == null) {
            appClipsActivity.setErrorThenFinish(1);
            return;
        }
        Rect cropBoundaries = appClipsActivity.mCropView.getCropBoundaries(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (cropBoundaries.isEmpty()) {
            appClipsActivity.setErrorThenFinish(1);
            return;
        }
        appClipsActivity.updateImageDimensions();
        AppClipsViewModel appClipsViewModel = appClipsActivity.mViewModel;
        UserHandle user = appClipsActivity.getUser();
        Executor executor = appClipsViewModel.mBgExecutor;
        AppClipsViewModel$$ExternalSyntheticLambda2 appClipsViewModel$$ExternalSyntheticLambda2 = new AppClipsViewModel$$ExternalSyntheticLambda2();
        appClipsViewModel$$ExternalSyntheticLambda2.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda2.f$1 = drawable;
        appClipsViewModel$$ExternalSyntheticLambda2.f$2 = cropBoundaries;
        appClipsViewModel$$ExternalSyntheticLambda2.f$3 = user;
        VarHandle.storeStoreFence();
        executor.execute(appClipsViewModel$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.screenshot.appclips.AppClipsActivity$1] */
    public AppClipsActivity(AppClipsViewModel.Factory factory, PackageManager packageManager, UserTracker userTracker, UiEventLogger uiEventLogger) {
        this.mViewModelFactory = factory;
        this.mPackageManager = packageManager;
        this.mUserTracker = userTracker;
        this.mUiEventLogger = uiEventLogger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBacklinksData(final List<InternalBacklinksData> list) {
        int i = 0;
        this.mBacklinksIncludeDataCheckBox.setVisibility(0);
        this.mBacklinksDataTextView.setVisibility(this.mBacklinksIncludeDataCheckBox.isChecked() ? 0 : 8);
        if (list.size() > 1) {
            HashMap map = new HashMap();
            for (InternalBacklinksData internalBacklinksData : list) {
                if (map.containsKey(internalBacklinksData.getDisplayLabel())) {
                    int iIntValue = ((Integer) map.get(internalBacklinksData.getDisplayLabel())).intValue();
                    if (iIntValue == 0) {
                        map.put(internalBacklinksData.getDisplayLabel(), 2);
                    } else {
                        map.put(internalBacklinksData.getDisplayLabel(), Integer.valueOf(iIntValue + 1));
                    }
                } else {
                    map.put(internalBacklinksData.getDisplayLabel(), 0);
                }
            }
            for (InternalBacklinksData internalBacklinksData2 : list.reversed()) {
                String displayLabel = internalBacklinksData2.getDisplayLabel();
                Integer num = (Integer) map.get(displayLabel);
                int iIntValue2 = num.intValue();
                if (iIntValue2 > 0) {
                    internalBacklinksData2.setDisplayLabel(getString(R.string.backlinks_duplicate_label_format, new Object[]{displayLabel, num}));
                    map.put(displayLabel, Integer.valueOf(iIntValue2 - 1));
                }
            }
            TextView textView = this.mBacklinksDataTextView;
            ListPopupWindow listPopupWindow = new ListPopupWindow(this);
            listPopupWindow.setAnchorView(textView);
            listPopupWindow.setOverlapAnchor(true);
            listPopupWindow.setBackgroundDrawable(AppCompatResources.getDrawable(this, R.drawable.backlinks_rounded_rectangle));
            AppClipsActivity$$ExternalSyntheticLambda1 appClipsActivity$$ExternalSyntheticLambda1 = new AppClipsActivity$$ExternalSyntheticLambda1();
            appClipsActivity$$ExternalSyntheticLambda1.f$0 = this;
            appClipsActivity$$ExternalSyntheticLambda1.f$1 = list;
            appClipsActivity$$ExternalSyntheticLambda1.f$2 = listPopupWindow;
            VarHandle.storeStoreFence();
            listPopupWindow.setOnItemClickListener(appClipsActivity$$ExternalSyntheticLambda1);
            ArrayAdapter arrayAdapter = new ArrayAdapter(this) { // from class: com.android.systemui.screenshot.appclips.AppClipsActivity.2
                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public final View getView(int i2, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
                    TextView textView2 = (TextView) super.getView(i2, view, viewGroup);
                    InternalBacklinksData internalBacklinksData3 = (InternalBacklinksData) list.get(i2);
                    textView2.setText(internalBacklinksData3.getDisplayLabel());
                    Drawable appIcon = internalBacklinksData3.getAppIcon();
                    AppClipsActivity appClipsActivity = AppClipsActivity.this;
                    PackageManager.ApplicationInfoFlags applicationInfoFlags = AppClipsActivity.APPLICATION_INFO_FLAGS;
                    int dimensionPixelSize = appClipsActivity.getResources().getDimensionPixelSize(R.dimen.appclips_backlinks_icon_size);
                    Rect rect = new Rect();
                    rect.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                    appIcon.setBounds(rect);
                    textView2.setCompoundDrawablesRelative(appIcon, null, null, null);
                    return textView2;
                }
            };
            arrayAdapter.addAll(list);
            listPopupWindow.setAdapter(arrayAdapter);
            TextView textView2 = this.mBacklinksDataTextView;
            AppClipsActivity$$ExternalSyntheticLambda2 appClipsActivity$$ExternalSyntheticLambda2 = new AppClipsActivity$$ExternalSyntheticLambda2(i);
            appClipsActivity$$ExternalSyntheticLambda2.f$0 = listPopupWindow;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda2);
        }
    }

    private void setError(int i) {
        if (this.mResultReceiver == null) {
            return;
        }
        try {
            this.mResultReceiver.send(-1, CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE"));
            if (i == 2) {
                this.mUiEventLogger.log(AppClipsEvent.SCREENSHOT_FOR_NOTE_CANCELLED, this.mCallingPackageUid, this.mCallingPackageName);
            }
        } catch (Exception e) {
            Log.e("AppClipsActivity", "Error while sending trampoline activity error code: " + i, e);
        }
        this.mResultReceiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorThenFinish(int i) {
        setError(i);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultThenFinish(Uri uri) {
        if (this.mResultReceiver == null) {
            return;
        }
        grantUriPermission(this.mCallingPackageName, uri, 1);
        Bundle bundle = new Bundle();
        bundle.putInt("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", 0);
        bundle.putParcelable(AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI, uri);
        InternalBacklinksData internalBacklinksData = (InternalBacklinksData) this.mViewModel.mSelectedBacklinksLiveData.getValue();
        if (this.mBacklinksIncludeDataCheckBox.getVisibility() == 0 && this.mBacklinksIncludeDataCheckBox.isChecked() && (internalBacklinksData instanceof InternalBacklinksData.BacklinksData)) {
            bundle.putParcelable(AppClipsTrampolineActivity.EXTRA_CLIP_DATA, ((InternalBacklinksData.BacklinksData) internalBacklinksData).getClipData());
            DebugLogger.INSTANCE.logcatMessage(this, new AppClipsActivity$$ExternalSyntheticLambda0());
        }
        try {
            this.mResultReceiver.send(-1, bundle);
            this.mUiEventLogger.log(AppClipsEvent.SCREENSHOT_FOR_NOTE_ACCEPTED, this.mCallingPackageUid, this.mCallingPackageName);
        } catch (Exception e) {
            Log.e("AppClipsActivity", "Error while sending data to trampoline activity", e);
        }
        this.mResultReceiver = null;
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenshot(Bitmap bitmap) {
        this.mRoot.setBackgroundColor(Utils.getColorAttr(android.R.attr.colorBackgroundFloating, this).getDefaultColor());
        this.mPreview.setImageDrawable(new BitmapDrawable(getResources(), bitmap));
        this.mPreview.setAlpha(1.0f);
        setContentView(this.mLayout);
        this.mRoot.requestApplyInsets();
    }

    private void setUpUiLogging(Intent intent) {
        String stringExtra = intent.getStringExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_NAME);
        this.mCallingPackageName = stringExtra;
        this.mCallingPackageUid = 0;
        try {
            this.mCallingPackageUid = this.mPackageManager.getApplicationInfoAsUser(stringExtra, APPLICATION_INFO_FLAGS, this.mUserTracker.getUserId()).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.d("AppClipsActivity", "Couldn't find notes app UID " + e);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        registerReceiver(this.mBroadcastReceiver, this.mIntentFilter, "com.android.systemui.permission.SELF", null, 4);
        Intent intent = getIntent();
        setUpUiLogging(intent);
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra(AppClipsTrampolineActivity.EXTRA_RESULT_RECEIVER, ResultReceiver.class);
        this.mResultReceiver = resultReceiver;
        int i2 = 1;
        if (resultReceiver == null) {
            setErrorThenFinish(1);
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.app_clips_screenshot, (ViewGroup) null);
        this.mLayout = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.root);
        this.mRoot = viewFindViewById;
        AppClipsActivity$$ExternalSyntheticLambda3 appClipsActivity$$ExternalSyntheticLambda3 = new AppClipsActivity$$ExternalSyntheticLambda3();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById, appClipsActivity$$ExternalSyntheticLambda3);
        this.mSave = (Button) this.mLayout.findViewById(R.id.save);
        this.mCancel = (Button) this.mLayout.findViewById(R.id.cancel);
        Button button = this.mSave;
        AppClipsActivity$$ExternalSyntheticLambda2 appClipsActivity$$ExternalSyntheticLambda2 = new AppClipsActivity$$ExternalSyntheticLambda2(i2);
        appClipsActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda2);
        Button button2 = this.mCancel;
        AppClipsActivity$$ExternalSyntheticLambda2 appClipsActivity$$ExternalSyntheticLambda22 = new AppClipsActivity$$ExternalSyntheticLambda2(i2);
        appClipsActivity$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda22);
        this.mCropView = (CropView) this.mLayout.findViewById(R.id.crop_view);
        ImageView imageView = (ImageView) this.mLayout.findViewById(R.id.preview);
        this.mPreview = imageView;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda5 = new AppClipsActivity$$ExternalSyntheticLambda5();
        appClipsActivity$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.addOnLayoutChangeListener(appClipsActivity$$ExternalSyntheticLambda5);
        this.mBacklinksDataTextView = (TextView) this.mLayout.findViewById(R.id.backlinks_data);
        CheckBox checkBox = (CheckBox) this.mLayout.findViewById(R.id.backlinks_include_data);
        this.mBacklinksIncludeDataCheckBox = checkBox;
        AppClipsActivity$$ExternalSyntheticLambda6 appClipsActivity$$ExternalSyntheticLambda6 = new AppClipsActivity$$ExternalSyntheticLambda6();
        appClipsActivity$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        checkBox.setOnCheckedChangeListener(appClipsActivity$$ExternalSyntheticLambda6);
        this.mBacklinksCrossProfileError = (TextView) this.mLayout.findViewById(R.id.backlinks_cross_profile_error);
        AppClipsViewModel appClipsViewModel = (AppClipsViewModel) new ViewModelProvider(this, this.mViewModelFactory).get(AppClipsViewModel.class);
        this.mViewModel = appClipsViewModel;
        LiveData screenshot = appClipsViewModel.getScreenshot();
        AppClipsActivity$$ExternalSyntheticLambda7 appClipsActivity$$ExternalSyntheticLambda7 = new AppClipsActivity$$ExternalSyntheticLambda7(i);
        appClipsActivity$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        screenshot.observe(this, appClipsActivity$$ExternalSyntheticLambda7);
        LiveData resultLiveData = this.mViewModel.getResultLiveData();
        AppClipsActivity$$ExternalSyntheticLambda7 appClipsActivity$$ExternalSyntheticLambda72 = new AppClipsActivity$$ExternalSyntheticLambda7(3);
        appClipsActivity$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        resultLiveData.observe(this, appClipsActivity$$ExternalSyntheticLambda72);
        LiveData errorLiveData = this.mViewModel.getErrorLiveData();
        AppClipsActivity$$ExternalSyntheticLambda7 appClipsActivity$$ExternalSyntheticLambda73 = new AppClipsActivity$$ExternalSyntheticLambda7(4);
        appClipsActivity$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        errorLiveData.observe(this, appClipsActivity$$ExternalSyntheticLambda73);
        LiveData backlinksLiveData = this.mViewModel.getBacklinksLiveData();
        AppClipsActivity$$ExternalSyntheticLambda7 appClipsActivity$$ExternalSyntheticLambda74 = new AppClipsActivity$$ExternalSyntheticLambda7(i2);
        appClipsActivity$$ExternalSyntheticLambda74.f$0 = this;
        VarHandle.storeStoreFence();
        backlinksLiveData.observe(this, appClipsActivity$$ExternalSyntheticLambda74);
        MutableLiveData mutableLiveData = this.mViewModel.mSelectedBacklinksLiveData;
        AppClipsActivity$$ExternalSyntheticLambda7 appClipsActivity$$ExternalSyntheticLambda75 = new AppClipsActivity$$ExternalSyntheticLambda7(2);
        appClipsActivity$$ExternalSyntheticLambda75.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData.observe(this, appClipsActivity$$ExternalSyntheticLambda75);
        if (bundle == null) {
            int displayId = getDisplayId();
            AppClipsViewModel appClipsViewModel2 = this.mViewModel;
            Executor executor = appClipsViewModel2.mBgExecutor;
            AppClipsViewModel$$ExternalSyntheticLambda1 appClipsViewModel$$ExternalSyntheticLambda1 = new AppClipsViewModel$$ExternalSyntheticLambda1();
            appClipsViewModel$$ExternalSyntheticLambda1.f$0 = appClipsViewModel2;
            appClipsViewModel$$ExternalSyntheticLambda1.f$1 = displayId;
            VarHandle.storeStoreFence();
            executor.execute(appClipsViewModel$$ExternalSyntheticLambda1);
            Set setOf = Set.of(Integer.valueOf(getTaskId()), Integer.valueOf(intent.getIntExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_TASK_ID, -1)));
            AppClipsViewModel appClipsViewModel3 = this.mViewModel;
            appClipsViewModel3.getClass();
            DebugLogger.INSTANCE.logcatMessage(appClipsViewModel3, new AppClipsViewModel$$ExternalSyntheticLambda0(i));
            SettableFuture settableFuture = new SettableFuture();
            Executor executor2 = appClipsViewModel3.mBgExecutor;
            AppClipsViewModel$$ExternalSyntheticLambda7 appClipsViewModel$$ExternalSyntheticLambda7 = new AppClipsViewModel$$ExternalSyntheticLambda7();
            appClipsViewModel$$ExternalSyntheticLambda7.f$0 = appClipsViewModel3;
            appClipsViewModel$$ExternalSyntheticLambda7.f$1 = displayId;
            appClipsViewModel$$ExternalSyntheticLambda7.f$2 = settableFuture;
            VarHandle.storeStoreFence();
            executor2.execute(appClipsViewModel$$ExternalSyntheticLambda7);
            ListenableFuture listenableFutureWithTimeout = Futures.withTimeout(settableFuture, Executors.newSingleThreadScheduledExecutor());
            AppClipsViewModel$$ExternalSyntheticLambda5 appClipsViewModel$$ExternalSyntheticLambda5 = new AppClipsViewModel$$ExternalSyntheticLambda5();
            appClipsViewModel$$ExternalSyntheticLambda5.f$0 = appClipsViewModel3;
            appClipsViewModel$$ExternalSyntheticLambda5.f$1 = setOf;
            VarHandle.storeStoreFence();
            AbstractTransformFuture.TransformFuture transformFutureTransform = Futures.transform(listenableFutureWithTimeout, appClipsViewModel$$ExternalSyntheticLambda5, appClipsViewModel3.mBgExecutor);
            AppClipsViewModel$$ExternalSyntheticLambda6 appClipsViewModel$$ExternalSyntheticLambda6 = new AppClipsViewModel$$ExternalSyntheticLambda6();
            Executor executor3 = appClipsViewModel3.mBgExecutor;
            int i3 = AbstractTransformFuture.$r8$clinit;
            executor3.getClass();
            AbstractTransformFuture.AsyncTransformFuture asyncTransformFuture = new AbstractTransformFuture.AsyncTransformFuture();
            asyncTransformFuture.inputFuture = transformFutureTransform;
            asyncTransformFuture.function = appClipsViewModel$$ExternalSyntheticLambda6;
            transformFutureTransform.addListener(MoreExecutors.rejectionPropagatingExecutor(executor3, asyncTransformFuture), asyncTransformFuture);
            AppClipsViewModel.AnonymousClass1 anonymousClass1 = new AppClipsViewModel.AnonymousClass1();
            anonymousClass1.this$0 = appClipsViewModel3;
            VarHandle.storeStoreFence();
            Futures.addCallback(asyncTransformFuture, anonymousClass1, appClipsViewModel3.mMainExecutor);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.mBroadcastReceiver);
        if (isFinishing() && this.mViewModel.getErrorLiveData().getValue() == null && this.mViewModel.getResultLiveData().getValue() == null) {
            setError(1);
        }
    }

    public final void updateImageDimensions() {
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = bounds.width() / bounds.height();
        int width = (this.mPreview.getWidth() - this.mPreview.getPaddingLeft()) - this.mPreview.getPaddingRight();
        int height = (this.mPreview.getHeight() - this.mPreview.getPaddingTop()) - this.mPreview.getPaddingBottom();
        float f = height;
        float f2 = width / f;
        CropView cropView = this.mCropView;
        if (fWidth > f2) {
            int i = (height - ((int) ((f * f2) / fWidth))) / 2;
            cropView.mExtraTopPadding = i;
            cropView.mExtraBottomPadding = i;
            cropView.invalidate();
            this.mCropView.setImageWidth(width);
            return;
        }
        int paddingTop = this.mPreview.getPaddingTop();
        int paddingBottom = this.mPreview.getPaddingBottom();
        cropView.mExtraTopPadding = paddingTop;
        cropView.mExtraBottomPadding = paddingBottom;
        cropView.invalidate();
        this.mCropView.setImageWidth((int) (f * fWidth));
    }
}
