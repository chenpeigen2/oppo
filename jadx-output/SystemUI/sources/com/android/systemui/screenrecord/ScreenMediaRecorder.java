package com.android.systemui.screenrecord;

import android.R;
import android.annotation.Nullable;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.MediaRecorder;
import android.media.ThumbnailUtils;
import android.media.projection.IMediaProjection;
import android.media.projection.IMediaProjectionManager;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.os.Handler;
import android.os.ServiceManager;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.ScreenInternalAudioRecorder;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenMediaRecorder {
    public ScreenInternalAudioRecorder mAudio;
    public final ScreenRecordingAudioSource mAudioSource;
    public final MediaProjectionCaptureTarget mCaptureRegion;
    public final Context mContext;
    public final int mDisplayId;
    public final Handler mHandler;
    public Surface mInputSurface;
    public final ScreenMediaRecorderListener mListener;
    public MediaProjection mMediaProjection;
    public MediaRecorder mMediaRecorder;
    public File mTempAudioFile;
    public File mTempVideoFile;
    public final int mUid;
    public VirtualDisplay mVirtualDisplay;
    public Long mStartTimeMillis = 0L;
    public final AtomicBoolean mIsStarted = new AtomicBoolean();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Closer implements Closeable {
        public List mCloseables;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            Throwable th = null;
            for (int i = 0; i < ((ArrayList) this.mCloseables).size(); i++) {
                try {
                    ((Closeable) ((ArrayList) this.mCloseables).get(i)).close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    } else {
                        th2.printStackTrace();
                    }
                }
            }
            if (th != null) {
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (!(th instanceof RuntimeException)) {
                    throw ((Error) th);
                }
                throw ((RuntimeException) th);
            }
        }

        public final void register(Closeable closeable) {
            this.mCloseables.add(closeable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaProjectionCallback extends MediaProjection.Callback {
        public ScreenMediaRecorderListener mListener;
        public int mUserId;

        @Override // android.media.projection.MediaProjection.Callback
        public final void onCapturedContentVisibilityChanged(boolean z) {
            if (z) {
                return;
            }
            Log.d("ScreenMediaRecorder", "Content became invisible");
            this.mListener.onStopped(this.mUserId);
        }

        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            Log.d("ScreenMediaRecorder", "Projection stopped");
            this.mListener.onStopped(this.mUserId);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedRecording {
        public Icon mThumbnailIcon;
        public Uri mUri;

        @Nullable
        public Icon getThumbnail() {
            return this.mThumbnailIcon;
        }

        public Uri getUri() {
            return this.mUri;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ScreenMediaRecorderListener {
        void onInfo(int i);

        void onStarted();

        void onStopped(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VideoParameters extends Record {
        public final int mHeight;
        public final int mRefreshRate;
        public final int mWidth;

        public VideoParameters(int i, int i2, int i3) {
            this.mWidth = i;
            this.mHeight = i2;
            this.mRefreshRate = i3;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof VideoParameters)) {
                return false;
            }
            VideoParameters videoParameters = (VideoParameters) obj;
            return this.mWidth == videoParameters.mWidth && this.mHeight == videoParameters.mHeight && this.mRefreshRate == videoParameters.mRefreshRate;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.mWidth;
            return (((i * 31) + this.mHeight) * 31) + this.mRefreshRate;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), Integer.valueOf(this.mRefreshRate)};
            String[] strArrSplit = "mWidth;mHeight;mRefreshRate".length() == 0 ? new String[0] : "mWidth;mHeight;mRefreshRate".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(VideoParameters.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public ScreenMediaRecorder(Context context, Handler handler, int i, ScreenRecordingAudioSource screenRecordingAudioSource, MediaProjectionCaptureTarget mediaProjectionCaptureTarget, int i2, ScreenMediaRecorderListener screenMediaRecorderListener) {
        this.mContext = context;
        this.mHandler = handler;
        this.mUid = i;
        this.mCaptureRegion = mediaProjectionCaptureTarget;
        this.mListener = screenMediaRecorderListener;
        this.mAudioSource = screenRecordingAudioSource;
        this.mDisplayId = i2;
    }

    private Size getRequiredThumbnailSize() throws Resources.NotFoundException {
        return new Size(this.mContext.getResources().getDimensionPixelSize(R.dimen.resolver_elevation), this.mContext.getResources().getDimensionPixelSize(R.dimen.resolver_edge_margin));
    }

    public final Uri createRecordingUri() {
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        String strM = this.mStartTimeMillis.longValue() > 0 ? String.format("screen-%s-%d.mp4", str, this.mStartTimeMillis) : Bundler$$ExternalSyntheticOutline0.m("screen-", str, ".mp4");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strM);
        contentValues.put("mime_type", "video/mp4");
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        return ContentProvider.maybeAddUserId(this.mContext.getContentResolver().insert(MediaStore.Video.Media.getContentUri("external_primary"), contentValues), this.mContext.getUserId());
    }

    public final void end(int i) throws IOException {
        if (!this.mIsStarted.compareAndSet(true, false)) {
            Log.d("ScreenMediaRecorder", "recording hasn't been started. Nothing to end");
            return;
        }
        Closer closer = new Closer();
        closer.mCloseables = new ArrayList();
        VarHandle.storeStoreFence();
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        Objects.requireNonNull(mediaRecorder);
        ScreenMediaRecorder$$ExternalSyntheticLambda0 screenMediaRecorder$$ExternalSyntheticLambda0 = new ScreenMediaRecorder$$ExternalSyntheticLambda0(0);
        screenMediaRecorder$$ExternalSyntheticLambda0.f$0 = mediaRecorder;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda0);
        MediaRecorder mediaRecorder2 = this.mMediaRecorder;
        Objects.requireNonNull(mediaRecorder2);
        ScreenMediaRecorder$$ExternalSyntheticLambda0 screenMediaRecorder$$ExternalSyntheticLambda02 = new ScreenMediaRecorder$$ExternalSyntheticLambda0(1);
        screenMediaRecorder$$ExternalSyntheticLambda02.f$0 = mediaRecorder2;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda02);
        Surface surface = this.mInputSurface;
        Objects.requireNonNull(surface);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda2 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(0);
        screenMediaRecorder$$ExternalSyntheticLambda2.f$0 = surface;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda2);
        VirtualDisplay virtualDisplay = this.mVirtualDisplay;
        Objects.requireNonNull(virtualDisplay);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda22 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(1);
        screenMediaRecorder$$ExternalSyntheticLambda22.f$0 = virtualDisplay;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda22);
        ScreenMediaRecorder$$ExternalSyntheticLambda4 screenMediaRecorder$$ExternalSyntheticLambda4 = new ScreenMediaRecorder$$ExternalSyntheticLambda4();
        screenMediaRecorder$$ExternalSyntheticLambda4.f$0 = this;
        screenMediaRecorder$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda4);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda23 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(2);
        screenMediaRecorder$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda23);
        closer.close();
        this.mMediaRecorder = null;
        this.mMediaProjection = null;
        Log.d("ScreenMediaRecorder", "end recording");
    }

    public final void release() {
        File file = this.mTempVideoFile;
        if (file != null) {
            file.delete();
        }
        File file2 = this.mTempAudioFile;
        if (file2 != null) {
            file2.delete();
        }
    }

    public final SavedRecording save(Uri uri) throws IOException {
        Log.d("ScreenMediaRecorder", uri.toString());
        ContentResolver contentResolver = this.mContext.getContentResolver();
        ScreenRecordingAudioSource screenRecordingAudioSource = ScreenRecordingAudioSource.MIC_AND_INTERNAL;
        ScreenRecordingAudioSource screenRecordingAudioSource2 = this.mAudioSource;
        if (screenRecordingAudioSource2 == screenRecordingAudioSource || screenRecordingAudioSource2 == ScreenRecordingAudioSource.INTERNAL) {
            try {
                Log.d("ScreenMediaRecorder", "muxing recording");
                File fileCreateTempFile = File.createTempFile("temp", ".mp4", this.mContext.getCacheDir());
                new ScreenRecordingMuxer(fileCreateTempFile.getAbsolutePath(), this.mTempVideoFile.getAbsolutePath(), this.mTempAudioFile.getAbsolutePath()).mux();
                this.mTempVideoFile.delete();
                this.mTempVideoFile = fileCreateTempFile;
            } catch (IOException e) {
                Log.e("ScreenMediaRecorder", "muxing recording " + e.getMessage());
                e.printStackTrace();
            }
        }
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, HangViewsConstants.JSON_ITEM_WHITE);
        Files.copy(this.mTempVideoFile.toPath(), outputStreamOpenOutputStream);
        outputStreamOpenOutputStream.close();
        File file = this.mTempAudioFile;
        if (file != null) {
            file.delete();
        }
        Icon iconCreateWithBitmap = null;
        try {
            iconCreateWithBitmap = Icon.createWithBitmap(ThumbnailUtils.createVideoThumbnail(this.mTempVideoFile, getRequiredThumbnailSize(), null));
        } catch (IOException e2) {
            Log.e("ScreenMediaRecorder", "Error creating thumbnail", e2);
        }
        SavedRecording savedRecording = new SavedRecording();
        savedRecording.mUri = uri;
        savedRecording.mThumbnailIcon = iconCreateWithBitmap;
        VarHandle.storeStoreFence();
        this.mTempVideoFile.delete();
        return savedRecording;
    }

    public final void start() throws IllegalStateException, IOException, IllegalArgumentException {
        int i;
        int heightAlignment;
        ScreenRecordingAudioSource screenRecordingAudioSource;
        VideoParameters videoParameters;
        Log.d("ScreenMediaRecorder", "start recording");
        ScreenRecordingAudioSource screenRecordingAudioSource2 = ScreenRecordingAudioSource.MIC_AND_INTERNAL;
        ScreenRecordingAudioSource screenRecordingAudioSource3 = this.mAudioSource;
        IMediaProjection iMediaProjectionAsInterface = IMediaProjection.Stub.asInterface(IMediaProjectionManager.Stub.asInterface(ServiceManager.getService("media_projection")).createProjection(this.mUid, this.mContext.getPackageName(), 0, false, this.mDisplayId).asBinder());
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.mCaptureRegion;
        if (mediaProjectionCaptureTarget != null) {
            iMediaProjectionAsInterface.setLaunchCookie(mediaProjectionCaptureTarget.getLaunchCookie());
            iMediaProjectionAsInterface.setTaskId(mediaProjectionCaptureTarget.getTaskId());
        }
        ScreenMediaRecorderListener screenMediaRecorderListener = this.mListener;
        int userId = this.mContext.getUserId();
        final MediaProjectionCallback mediaProjectionCallback = new MediaProjectionCallback();
        mediaProjectionCallback.mListener = screenMediaRecorderListener;
        mediaProjectionCallback.mUserId = userId;
        VarHandle.storeStoreFence();
        MediaProjection mediaProjection = new MediaProjection(this.mContext, iMediaProjectionAsInterface);
        this.mMediaProjection = mediaProjection;
        mediaProjection.registerCallback(mediaProjectionCallback, this.mHandler);
        File cacheDir = this.mContext.getCacheDir();
        cacheDir.mkdirs();
        this.mTempVideoFile = File.createTempFile("temp", ".mp4", cacheDir);
        MediaRecorder mediaRecorder = new MediaRecorder(this.mContext);
        this.mMediaRecorder = mediaRecorder;
        ScreenRecordingAudioSource screenRecordingAudioSource4 = ScreenRecordingAudioSource.MIC;
        if (screenRecordingAudioSource3 == screenRecordingAudioSource4) {
            mediaRecorder.setAudioSource(0);
        }
        this.mMediaRecorder.setVideoSource(2);
        this.mMediaRecorder.setOutputFormat(2);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = ((DisplayManager) this.mContext.getSystemService(DisplayManager.class)).getDisplay(this.mDisplayId);
        display.getRealMetrics(displayMetrics);
        int refreshRate = (int) display.getRefreshRate();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
        mediaCodecCreateEncoderByType.release();
        int iIntValue = ((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue();
        int iIntValue2 = ((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue();
        int widthAlignment = i2 % videoCapabilities.getWidthAlignment() != 0 ? i2 - (i2 % videoCapabilities.getWidthAlignment()) : i2;
        if (i3 % videoCapabilities.getHeightAlignment() != 0) {
            i = 2;
            heightAlignment = i3 - (i3 % videoCapabilities.getHeightAlignment());
        } else {
            i = 2;
            heightAlignment = i3;
        }
        if (iIntValue < widthAlignment || iIntValue2 < heightAlignment || !videoCapabilities.isSizeSupported(widthAlignment, heightAlignment)) {
            double d = iIntValue;
            screenRecordingAudioSource = screenRecordingAudioSource3;
            double d2 = i2;
            double d3 = i3;
            double dMin = Math.min(d / d2, iIntValue2 / d3);
            int widthAlignment2 = (int) (d2 * dMin);
            int heightAlignment2 = (int) (d3 * dMin);
            if (widthAlignment2 % videoCapabilities.getWidthAlignment() != 0) {
                widthAlignment2 -= widthAlignment2 % videoCapabilities.getWidthAlignment();
            }
            if (heightAlignment2 % videoCapabilities.getHeightAlignment() != 0) {
                heightAlignment2 -= heightAlignment2 % videoCapabilities.getHeightAlignment();
            }
            int iMin = Math.min(((Double) videoCapabilities.getSupportedFrameRatesFor(widthAlignment2, heightAlignment2).getUpper()).intValue() / 2, 30);
            if (iMin < refreshRate) {
                refreshRate = iMin;
            }
            videoParameters = new VideoParameters(widthAlignment2, heightAlignment2, refreshRate);
            Log.d("ScreenMediaRecorder", "Resized to parameters: " + videoParameters);
        } else {
            int iMin2 = Math.min(((Double) videoCapabilities.getSupportedFrameRatesFor(widthAlignment, heightAlignment).getUpper()).intValue() / 2, 30);
            if (iMin2 < refreshRate) {
                refreshRate = iMin2;
            }
            videoParameters = new VideoParameters(widthAlignment, heightAlignment, refreshRate);
            Log.d("ScreenMediaRecorder", "Screen size supported with parameters: " + videoParameters);
            screenRecordingAudioSource = screenRecordingAudioSource3;
        }
        this.mMediaRecorder.setVideoEncoder(i);
        this.mMediaRecorder.setVideoEncodingProfileLevel(8, 256);
        this.mMediaRecorder.setVideoSize(videoParameters.mWidth, videoParameters.mHeight);
        this.mMediaRecorder.setVideoFrameRate(videoParameters.mRefreshRate);
        this.mMediaRecorder.setVideoEncodingBitRate((((videoParameters.mWidth * videoParameters.mHeight) * videoParameters.mRefreshRate) / 30) * 6);
        this.mMediaRecorder.setMaxDuration(3600000);
        this.mMediaRecorder.setMaxFileSize(5000000000L);
        if (screenRecordingAudioSource == screenRecordingAudioSource4) {
            this.mMediaRecorder.setAudioEncoder(4);
            this.mMediaRecorder.setAudioChannels(1);
            this.mMediaRecorder.setAudioEncodingBitRate(196000);
            this.mMediaRecorder.setAudioSamplingRate(44100);
        }
        this.mMediaRecorder.setOutputFile(this.mTempVideoFile);
        this.mMediaRecorder.prepare();
        Surface surface = this.mMediaRecorder.getSurface();
        this.mInputSurface = surface;
        this.mVirtualDisplay = this.mMediaProjection.createVirtualDisplay("Recording Display", videoParameters.mWidth, videoParameters.mHeight, displayMetrics.densityDpi, 16, surface, new VirtualDisplay.Callback() { // from class: com.android.systemui.screenrecord.ScreenMediaRecorder.1
            @Override // android.hardware.display.VirtualDisplay.Callback
            public final void onStopped() {
                mediaProjectionCallback.onStop();
            }
        }, this.mHandler);
        MediaRecorder mediaRecorder2 = this.mMediaRecorder;
        ScreenMediaRecorder$$ExternalSyntheticLambda6 screenMediaRecorder$$ExternalSyntheticLambda6 = new ScreenMediaRecorder$$ExternalSyntheticLambda6();
        screenMediaRecorder$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        mediaRecorder2.setOnInfoListener(screenMediaRecorder$$ExternalSyntheticLambda6);
        ScreenRecordingAudioSource screenRecordingAudioSource5 = ScreenRecordingAudioSource.INTERNAL;
        if (screenRecordingAudioSource == screenRecordingAudioSource5 || screenRecordingAudioSource == screenRecordingAudioSource2) {
            File fileCreateTempFile = File.createTempFile("temp", ".aac", this.mContext.getCacheDir());
            this.mTempAudioFile = fileCreateTempFile;
            String absolutePath = fileCreateTempFile.getAbsolutePath();
            MediaProjection mediaProjection2 = this.mMediaProjection;
            boolean z = screenRecordingAudioSource == screenRecordingAudioSource2;
            ScreenInternalAudioRecorder screenInternalAudioRecorder = new ScreenInternalAudioRecorder();
            screenInternalAudioRecorder.mConfig = new ScreenInternalAudioRecorder.Config();
            screenInternalAudioRecorder.mTrackId = -1;
            screenInternalAudioRecorder.mMic = z;
            screenInternalAudioRecorder.mMuxer = new MediaMuxer(absolutePath, 0);
            Fragment$5$$ExternalSyntheticOutline0.m("creating audio file ", absolutePath, "ScreenAudioRecorder");
            int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2) * 2;
            Log.d("ScreenAudioRecorder", "audio buffer size: " + minBufferSize);
            screenInternalAudioRecorder.mAudioRecord = new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(44100).setChannelMask(4).build()).setAudioPlaybackCaptureConfig(new AudioPlaybackCaptureConfiguration.Builder(mediaProjection2).addMatchingUsage(1).addMatchingUsage(0).addMatchingUsage(14).build()).build();
            if (z) {
                screenInternalAudioRecorder.mAudioRecordMic = new AudioRecord(7, 44100, 16, 2, minBufferSize);
            }
            screenInternalAudioRecorder.mCodec = MediaCodec.createEncoderByType("audio/mp4a-latm");
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 44100, 1);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("bitrate", 196000);
            mediaFormatCreateAudioFormat.setInteger("pcm-encoding", 2);
            screenInternalAudioRecorder.mCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            ScreenInternalAudioRecorder$$ExternalSyntheticLambda0 screenInternalAudioRecorder$$ExternalSyntheticLambda0 = new ScreenInternalAudioRecorder$$ExternalSyntheticLambda0();
            screenInternalAudioRecorder$$ExternalSyntheticLambda0.f$0 = screenInternalAudioRecorder;
            screenInternalAudioRecorder$$ExternalSyntheticLambda0.f$1 = minBufferSize;
            VarHandle.storeStoreFence();
            screenInternalAudioRecorder.mThread = new Thread(screenInternalAudioRecorder$$ExternalSyntheticLambda0);
            this.mAudio = screenInternalAudioRecorder;
        }
        this.mMediaRecorder.start();
        this.mStartTimeMillis = Long.valueOf(System.currentTimeMillis());
        this.mListener.onStarted();
        ScreenRecordingAudioSource screenRecordingAudioSource6 = this.mAudioSource;
        if (screenRecordingAudioSource6 == screenRecordingAudioSource5 || screenRecordingAudioSource6 == screenRecordingAudioSource2) {
            ScreenInternalAudioRecorder screenInternalAudioRecorder2 = this.mAudio;
            synchronized (screenInternalAudioRecorder2) {
                try {
                    if (screenInternalAudioRecorder2.mStarted) {
                        if (screenInternalAudioRecorder2.mThread != null) {
                            throw new IllegalStateException("Recording already started");
                        }
                        throw new IllegalStateException("Recording stopped and can't restart (single use)");
                    }
                    screenInternalAudioRecorder2.mStarted = true;
                    screenInternalAudioRecorder2.mAudioRecord.startRecording();
                    if (screenInternalAudioRecorder2.mMic) {
                        screenInternalAudioRecorder2.mAudioRecordMic.startRecording();
                    }
                    Log.d("ScreenAudioRecorder", "channel count " + screenInternalAudioRecorder2.mAudioRecord.getChannelCount());
                    screenInternalAudioRecorder2.mCodec.start();
                    if (screenInternalAudioRecorder2.mAudioRecord.getRecordingState() != 3) {
                        throw new IllegalStateException("Audio recording failed to start");
                    }
                    screenInternalAudioRecorder2.mThread.start();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.mIsStarted.set(true);
    }
}
