package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Matrix;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.R;
import com.android.systemui.screenshot.ActionIntentCreator;
import com.android.systemui.screenshot.ActionIntentExecutor;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ImageExporter$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.ImageExporter$$ExternalSyntheticLambda2;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.CropView;
import com.android.systemui.screenshot.scroll.ImageLoader;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class LongScreenshotActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActionIntentExecutor mActionExecutor;
    public final ActionIntentCreator mActionIntentCreator;
    public final Executor mBackgroundExecutor;
    public CallbackToFutureAdapter.SafeFuture mCacheLoadFuture;
    public CallbackToFutureAdapter.SafeFuture mCacheSaveFuture;
    public View mCancel;
    public CropView mCropView;
    public View mEdit;
    public ImageView mEnterTransitionView;
    public final ImageExporter mImageExporter;
    public ScrollCaptureController.LongScreenshot mLongScreenshot;
    public final LongScreenshotData mLongScreenshotHolder;
    public MagnifierView mMagnifierView;
    public Uri mOriginalScreenshotUri;
    public Bitmap mOutputBitmap;
    public ImageView mPreview;
    public View mSave;
    public File mSavedImagePath;
    public UserHandle mScreenshotUserHandle;
    public ScrollCaptureResponse mScrollCaptureResponse;
    public View mShare;
    public boolean mTransitionStarted;
    public ImageView mTransitionView;
    public final UiEventLogger mUiEventLogger;
    public final Executor mUiExecutor;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class PendingAction {
        public static final /* synthetic */ PendingAction[] $VALUES;
        public static final PendingAction EDIT;
        public static final PendingAction SAVE;
        public static final PendingAction SHARE;

        static {
            PendingAction pendingAction = new PendingAction("SHARE", 0);
            SHARE = pendingAction;
            PendingAction pendingAction2 = new PendingAction("EDIT", 1);
            EDIT = pendingAction2;
            PendingAction pendingAction3 = new PendingAction("SAVE", 2);
            SAVE = pendingAction3;
            $VALUES = new PendingAction[]{pendingAction, pendingAction2, pendingAction3};
        }

        public static PendingAction valueOf(String str) {
            return (PendingAction) Enum.valueOf(PendingAction.class, str);
        }

        public static PendingAction[] values() {
            return (PendingAction[]) $VALUES.clone();
        }
    }

    /* renamed from: $r8$lambda$6ZTH8IjXJPpjsVSb8qNub-M3CmA, reason: not valid java name */
    public static void m6644$r8$lambda$6ZTH8IjXJPpjsVSb8qNubM3CmA(LongScreenshotActivity longScreenshotActivity, PendingAction pendingAction, CallbackToFutureAdapter.SafeFuture safeFuture) {
        ActionIntentCreator actionIntentCreator = longScreenshotActivity.mActionIntentCreator;
        int i = 1;
        longScreenshotActivity.setButtonsEnabled(true);
        try {
            ImageExporter.Result result = (ImageExporter.Result) safeFuture.get();
            Uri uri = longScreenshotActivity.mOriginalScreenshotUri;
            if (uri != null && !Uri.EMPTY.equals(uri)) {
                Log.i("Screenshot", "Scroll capture saved, deleting original screenshot " + longScreenshotActivity.mOriginalScreenshotUri);
                longScreenshotActivity.getContentResolver().delete(longScreenshotActivity.mOriginalScreenshotUri, null, null);
            }
            Uri uriWithoutUserId = ContentProvider.getUriWithoutUserId(result.uri);
            Log.e("Screenshot", pendingAction + " uri=" + uriWithoutUserId);
            int iOrdinal = pendingAction.ordinal();
            if (iOrdinal == 0) {
                longScreenshotActivity.mActionExecutor.launchIntentAsync(actionIntentCreator.createShare(uriWithoutUserId), longScreenshotActivity.mScreenshotUserHandle, false, null, null);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                longScreenshotActivity.finishAndRemoveTask();
            } else {
                if (longScreenshotActivity.mScreenshotUserHandle != Process.myUserHandle()) {
                    LongScreenshotActivity$$ExternalSyntheticLambda8 longScreenshotActivity$$ExternalSyntheticLambda8 = new LongScreenshotActivity$$ExternalSyntheticLambda8(0);
                    longScreenshotActivity$$ExternalSyntheticLambda8.f$0 = longScreenshotActivity;
                    VarHandle.storeStoreFence();
                    actionIntentCreator.createEdit(uriWithoutUserId, longScreenshotActivity$$ExternalSyntheticLambda8);
                    return;
                }
                LongScreenshotActivity$$ExternalSyntheticLambda8 longScreenshotActivity$$ExternalSyntheticLambda82 = new LongScreenshotActivity$$ExternalSyntheticLambda8(i);
                longScreenshotActivity$$ExternalSyntheticLambda82.f$0 = longScreenshotActivity;
                VarHandle.storeStoreFence();
                actionIntentCreator.createEdit(uriWithoutUserId, longScreenshotActivity$$ExternalSyntheticLambda82);
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e("Screenshot", "failed to export", e);
        }
    }

    public static void $r8$lambda$AKhoAjDWW24UTwZdM5QLD3oY6ZA(LongScreenshotActivity longScreenshotActivity, View view) {
        int id = view.getId();
        view.setPressed(true);
        longScreenshotActivity.setButtonsEnabled(false);
        if (id == R.id.save) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_SAVED);
            longScreenshotActivity.startExport(PendingAction.SAVE);
            return;
        }
        if (id == R.id.edit) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_EDIT);
            longScreenshotActivity.startExport(PendingAction.EDIT);
        } else if (id == R.id.share) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_SHARE);
            longScreenshotActivity.startExport(PendingAction.SHARE);
        } else if (id == R.id.cancel) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_EXIT);
            longScreenshotActivity.finishAndRemoveTask();
        }
    }

    /* renamed from: $r8$lambda$sGWhX7UshiwR-G1oGixE288Epm8, reason: not valid java name */
    public static void m6645$r8$lambda$sGWhX7UshiwRG1oGixE288Epm8(LongScreenshotActivity longScreenshotActivity, float f, float f2) {
        longScreenshotActivity.mPreview.animate().alpha(1.0f);
        longScreenshotActivity.mCropView.setBoundaryPosition(f, CropView.CropBoundary.TOP);
        longScreenshotActivity.mCropView.setBoundaryPosition(f2, CropView.CropBoundary.BOTTOM);
        CropView cropView = longScreenshotActivity.mCropView;
        cropView.mEntranceInterpolation = 0.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        CropView$$ExternalSyntheticLambda0 cropView$$ExternalSyntheticLambda0 = new CropView$$ExternalSyntheticLambda0();
        cropView$$ExternalSyntheticLambda0.f$0 = cropView;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(cropView$$ExternalSyntheticLambda0);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setDuration(750L);
        valueAnimator.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimator.start();
        longScreenshotActivity.mCropView.setVisibility(0);
        longScreenshotActivity.setButtonsEnabled(true);
    }

    public LongScreenshotActivity(UiEventLogger uiEventLogger, ImageExporter imageExporter, Executor executor, Executor executor2, LongScreenshotData longScreenshotData, ActionIntentExecutor actionIntentExecutor, ActionIntentCreator actionIntentCreator) {
        this.mUiEventLogger = uiEventLogger;
        this.mUiExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mImageExporter = imageExporter;
        this.mLongScreenshotHolder = longScreenshotData;
        this.mActionExecutor = actionIntentExecutor;
        this.mActionIntentCreator = actionIntentCreator;
    }

    private void setButtonsEnabled(boolean z) {
        this.mSave.setEnabled(z);
        this.mEdit.setEnabled(z);
        this.mShare.setEnabled(z);
    }

    public final void onCachedImageLoaded(ImageLoader.Result result) {
        this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_CACHED_IMAGE_LOADED);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), result.mBitmap);
        this.mPreview.setImageDrawable(bitmapDrawable);
        this.mPreview.setAlpha(1.0f);
        MagnifierView magnifierView = this.mMagnifierView;
        int width = result.mBitmap.getWidth();
        int height = result.mBitmap.getHeight();
        magnifierView.mDrawable = bitmapDrawable;
        bitmapDrawable.setBounds(0, 0, width, height);
        magnifierView.invalidate();
        this.mCropView.setVisibility(0);
        this.mSavedImagePath = result.mFilename;
        setButtonsEnabled(true);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setDecorFitsSystemWindows(false);
        setContentView(R.layout.long_screenshot);
        this.mPreview = (ImageView) requireViewById(R.id.preview);
        this.mSave = requireViewById(R.id.save);
        this.mEdit = requireViewById(R.id.edit);
        this.mShare = requireViewById(R.id.share);
        this.mCancel = requireViewById(R.id.cancel);
        this.mCropView = (CropView) requireViewById(R.id.crop_view);
        MagnifierView magnifierView = (MagnifierView) requireViewById(R.id.magnifier);
        this.mMagnifierView = magnifierView;
        this.mCropView.setCropInteractionListener(magnifierView);
        this.mTransitionView = (ImageView) requireViewById(R.id.transition);
        this.mEnterTransitionView = (ImageView) requireViewById(R.id.enter_transition);
        View view = this.mSave;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda1 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda1);
        View view2 = this.mCancel;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda12 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda12);
        View view3 = this.mEdit;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda13 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        view3.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda13);
        View view4 = this.mShare;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda14 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda14);
        ImageView imageView = this.mPreview;
        LongScreenshotActivity$$ExternalSyntheticLambda2 longScreenshotActivity$$ExternalSyntheticLambda2 = new LongScreenshotActivity$$ExternalSyntheticLambda2();
        longScreenshotActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.addOnLayoutChangeListener(longScreenshotActivity$$ExternalSyntheticLambda2);
        requireViewById(R.id.root).setOnApplyWindowInsetsListener(new LongScreenshotActivity$$ExternalSyntheticLambda3());
        Intent intent = getIntent();
        this.mScrollCaptureResponse = intent.getParcelableExtra("capture-response");
        this.mScreenshotUserHandle = (UserHandle) intent.getParcelableExtra("screenshot-userhandle", UserHandle.class);
        this.mOriginalScreenshotUri = (Uri) intent.getParcelableExtra("original-screenshot", Uri.class);
        if (this.mScreenshotUserHandle == null) {
            this.mScreenshotUserHandle = Process.myUserHandle();
        }
        if (bundle != null) {
            String string = bundle.getString("saved-image-path");
            if (string == null) {
                Log.e("Screenshot", "Missing saved state entry with key 'saved-image-path'!");
                finishAndRemoveTask();
                return;
            }
            this.mSavedImagePath = new File(string);
            new ImageLoader(getContentResolver());
            File file = this.mSavedImagePath;
            ImageLoader$$ExternalSyntheticLambda0 imageLoader$$ExternalSyntheticLambda0 = new ImageLoader$$ExternalSyntheticLambda0();
            imageLoader$$ExternalSyntheticLambda0.f$0 = file;
            VarHandle.storeStoreFence();
            this.mCacheLoadFuture = CallbackToFutureAdapter.getFuture(imageLoader$$ExternalSyntheticLambda0);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        File file = this.mSavedImagePath;
        if (file != null) {
            bundle.putString("saved-image-path", file.getPath());
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_STARTED);
        if (this.mPreview.getDrawable() != null) {
            return;
        }
        if (this.mCacheLoadFuture != null) {
            Log.d("Screenshot", "mCacheLoadFuture != null");
            CallbackToFutureAdapter.SafeFuture safeFuture = this.mCacheLoadFuture;
            LongScreenshotActivity$$ExternalSyntheticLambda0 longScreenshotActivity$$ExternalSyntheticLambda0 = new LongScreenshotActivity$$ExternalSyntheticLambda0();
            longScreenshotActivity$$ExternalSyntheticLambda0.f$0 = this;
            longScreenshotActivity$$ExternalSyntheticLambda0.f$1 = safeFuture;
            VarHandle.storeStoreFence();
            safeFuture.delegate.addListener(this.mUiExecutor, longScreenshotActivity$$ExternalSyntheticLambda0);
            this.mCacheLoadFuture = null;
            return;
        }
        ScrollCaptureController.LongScreenshot longScreenshot = (ScrollCaptureController.LongScreenshot) this.mLongScreenshotHolder.mLongScreenshot.getAndSet(null);
        if (longScreenshot == null) {
            Log.e("Screenshot", "No long screenshot available!");
            finishAndRemoveTask();
            return;
        }
        Log.i("Screenshot", "Completed: " + longScreenshot);
        this.mLongScreenshot = longScreenshot;
        Drawable drawable = longScreenshot.getDrawable();
        this.mPreview.setImageDrawable(drawable);
        MagnifierView magnifierView = this.mMagnifierView;
        Drawable drawable2 = this.mLongScreenshot.getDrawable();
        int width = this.mLongScreenshot.getWidth();
        int height = this.mLongScreenshot.getHeight();
        magnifierView.mDrawable = drawable2;
        drawable2.setBounds(0, 0, width, height);
        magnifierView.invalidate();
        Log.i("Screenshot", "Completed: " + longScreenshot);
        float fMax = Math.max(0.0f, ((float) (-this.mLongScreenshot.getTop())) / ((float) this.mLongScreenshot.getHeight()));
        float fMin = Math.min(1.0f, 1.0f - (((float) (this.mLongScreenshot.getBottom() - this.mLongScreenshot.getPageHeight())) / ((float) this.mLongScreenshot.getHeight())));
        Log.i("Screenshot", "topFraction: " + fMax);
        Log.i("Screenshot", "bottomFraction: " + fMin);
        this.mEnterTransitionView.setImageDrawable(drawable);
        ImageView imageView = this.mEnterTransitionView;
        LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4 = new LongScreenshotActivity$$ExternalSyntheticLambda4(0);
        longScreenshotActivity$$ExternalSyntheticLambda4.f$0 = this;
        longScreenshotActivity$$ExternalSyntheticLambda4.f$1 = fMax;
        longScreenshotActivity$$ExternalSyntheticLambda4.f$2 = fMin;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(imageView, longScreenshotActivity$$ExternalSyntheticLambda4);
        Executor executor = this.mBackgroundExecutor;
        Bitmap bitmap = this.mLongScreenshot.toBitmap();
        File file = new File(getCacheDir(), "long_screenshot_cache.png");
        ImageExporter imageExporter = this.mImageExporter;
        imageExporter.getClass();
        ImageExporter$$ExternalSyntheticLambda2 imageExporter$$ExternalSyntheticLambda2 = new ImageExporter$$ExternalSyntheticLambda2();
        imageExporter$$ExternalSyntheticLambda2.f$0 = imageExporter;
        imageExporter$$ExternalSyntheticLambda2.f$1 = executor;
        imageExporter$$ExternalSyntheticLambda2.f$2 = file;
        imageExporter$$ExternalSyntheticLambda2.f$3 = bitmap;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda2);
        this.mCacheSaveFuture = future;
        LongScreenshotActivity$$ExternalSyntheticLambda5 longScreenshotActivity$$ExternalSyntheticLambda5 = new LongScreenshotActivity$$ExternalSyntheticLambda5();
        longScreenshotActivity$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mUiExecutor, longScreenshotActivity$$ExternalSyntheticLambda5);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.mTransitionStarted) {
            finish();
        }
        if (isFinishing()) {
            this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_FINISHED);
            ScrollCaptureResponse scrollCaptureResponse = this.mScrollCaptureResponse;
            if (scrollCaptureResponse != null) {
                scrollCaptureResponse.close();
            }
            CallbackToFutureAdapter.SafeFuture safeFuture = this.mCacheSaveFuture;
            if (safeFuture != null) {
                safeFuture.cancel(true);
            }
            File file = this.mSavedImagePath;
            if (file != null) {
                file.delete();
                this.mSavedImagePath = null;
            }
            ScrollCaptureController.LongScreenshot longScreenshot = this.mLongScreenshot;
            if (longScreenshot != null) {
                longScreenshot.mImageTileSet.clear();
                longScreenshot.mSession.release();
            }
        }
    }

    public final void startExport(PendingAction pendingAction) {
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            Log.e("Screenshot", "No drawable, skipping export!");
            return;
        }
        Rect cropBoundaries = this.mCropView.getCropBoundaries(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (cropBoundaries.isEmpty()) {
            Log.w("Screenshot", "Crop bounds empty, skipping export.");
            return;
        }
        updateImageDimensions();
        RenderNode renderNode = new RenderNode("Bitmap Export");
        renderNode.setPosition(0, 0, cropBoundaries.width(), cropBoundaries.height());
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        recordingCanvasBeginRecording.translate(-cropBoundaries.left, -cropBoundaries.top);
        recordingCanvasBeginRecording.clipRect(cropBoundaries);
        drawable.draw(recordingCanvasBeginRecording);
        renderNode.endRecording();
        this.mOutputBitmap = HardwareRenderer.createHardwareBitmap(renderNode, cropBoundaries.width(), cropBoundaries.height());
        Executor executor = this.mBackgroundExecutor;
        UUID uuidRandomUUID = UUID.randomUUID();
        Bitmap bitmap = this.mOutputBitmap;
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        UserHandle userHandle = this.mScreenshotUserHandle;
        ImageExporter imageExporter = this.mImageExporter;
        ContentResolver contentResolver = imageExporter.mResolver;
        Bitmap.CompressFormat compressFormat = imageExporter.mCompressFormat;
        ImageExporter.Task task = new ImageExporter.Task(contentResolver, uuidRandomUUID, bitmap, zonedDateTimeNow, compressFormat, imageExporter.mQuality, userHandle, ImageExporter.createFilename(zonedDateTimeNow, compressFormat, 0), null);
        ImageExporter$$ExternalSyntheticLambda0 imageExporter$$ExternalSyntheticLambda0 = new ImageExporter$$ExternalSyntheticLambda0();
        imageExporter$$ExternalSyntheticLambda0.f$0 = executor;
        imageExporter$$ExternalSyntheticLambda0.f$1 = task;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda0);
        LongScreenshotActivity$$ExternalSyntheticLambda6 longScreenshotActivity$$ExternalSyntheticLambda6 = new LongScreenshotActivity$$ExternalSyntheticLambda6();
        longScreenshotActivity$$ExternalSyntheticLambda6.f$0 = this;
        longScreenshotActivity$$ExternalSyntheticLambda6.f$1 = pendingAction;
        longScreenshotActivity$$ExternalSyntheticLambda6.f$2 = future;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mUiExecutor, longScreenshotActivity$$ExternalSyntheticLambda6);
    }

    public final void updateImageDimensions() {
        int i;
        float intrinsicHeight;
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = bounds.width() / bounds.height();
        int width = (this.mPreview.getWidth() - this.mPreview.getPaddingLeft()) - this.mPreview.getPaddingRight();
        int height = (this.mPreview.getHeight() - this.mPreview.getPaddingTop()) - this.mPreview.getPaddingBottom();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int paddingLeft = this.mPreview.getPaddingLeft();
        int paddingTop = this.mPreview.getPaddingTop();
        CropView cropView = this.mCropView;
        ImageView imageView = this.mPreview;
        if (fWidth > f3) {
            int i2 = (int) ((f3 * f2) / fWidth);
            int i3 = (height - i2) / 2;
            int paddingTop2 = imageView.getPaddingTop() + i3;
            int paddingBottom = this.mPreview.getPaddingBottom() + i3;
            cropView.mExtraTopPadding = paddingTop2;
            cropView.mExtraBottomPadding = paddingBottom;
            cropView.invalidate();
            paddingTop += i3;
            this.mCropView.setImageWidth(width);
            intrinsicHeight = f / this.mPreview.getDrawable().getIntrinsicWidth();
            height = i2;
            i = i3;
        } else {
            int i4 = (int) ((f * fWidth) / f3);
            paddingLeft = ListPopupWindow$$ExternalSyntheticOutline0.m(width, i4, 2, paddingLeft);
            int paddingTop3 = imageView.getPaddingTop();
            int paddingBottom2 = this.mPreview.getPaddingBottom();
            cropView.mExtraTopPadding = paddingTop3;
            cropView.mExtraBottomPadding = paddingBottom2;
            cropView.invalidate();
            this.mCropView.setImageWidth((int) (fWidth * f2));
            i = 0;
            intrinsicHeight = f2 / this.mPreview.getDrawable().getIntrinsicHeight();
            width = i4;
        }
        Rect cropBoundaries = this.mCropView.getCropBoundaries(width, height);
        this.mTransitionView.setTranslationX(paddingLeft + cropBoundaries.left);
        this.mTransitionView.setTranslationY(paddingTop + cropBoundaries.top);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.mTransitionView.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = cropBoundaries.width();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = cropBoundaries.height();
        this.mTransitionView.setLayoutParams(layoutParams);
        if (this.mLongScreenshot != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.mEnterTransitionView.getLayoutParams();
            float fMax = Math.max(0.0f, (-this.mLongScreenshot.getTop()) / this.mLongScreenshot.getHeight());
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) (drawable.getIntrinsicWidth() * intrinsicHeight);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (this.mLongScreenshot.getPageHeight() * intrinsicHeight);
            this.mEnterTransitionView.setLayoutParams(layoutParams2);
            Matrix matrix = new Matrix();
            matrix.setScale(intrinsicHeight, intrinsicHeight);
            matrix.postTranslate(0.0f, (-intrinsicHeight) * drawable.getIntrinsicHeight() * fMax);
            this.mEnterTransitionView.setImageMatrix(matrix);
            this.mEnterTransitionView.setTranslationY((fMax * f2) + this.mPreview.getPaddingTop() + i);
        }
    }
}
