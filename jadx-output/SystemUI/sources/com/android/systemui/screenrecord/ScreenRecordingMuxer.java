package com.android.systemui.screenrecord;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingMuxer {
    public final ArrayMap mExtractorIndexToMuxerIndex = new ArrayMap();
    public final ArrayList mExtractors = new ArrayList();
    public final String[] mFiles;
    public final String mOutFile;

    public ScreenRecordingMuxer(String str, String... strArr) {
        this.mFiles = strArr;
        this.mOutFile = str;
        ExifInterface$$ExternalSyntheticOutline1.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("out: ", str, " , in: "), strArr[0], "ScreenRecordingMuxer");
    }

    public final void mux() throws IOException {
        int i = 0;
        MediaMuxer mediaMuxer = new MediaMuxer(this.mOutFile, 0);
        for (String str : this.mFiles) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " track count: ");
                sbM16m.append(mediaExtractor.getTrackCount());
                Log.d("ScreenRecordingMuxer", sbM16m.toString());
                this.mExtractors.add(mediaExtractor);
                for (int i2 = 0; i2 < mediaExtractor.getTrackCount(); i2++) {
                    int iAddTrack = mediaMuxer.addTrack(mediaExtractor.getTrackFormat(i2));
                    Log.d("ScreenRecordingMuxer", "created extractor format" + mediaExtractor.getTrackFormat(i2).toString());
                    this.mExtractorIndexToMuxerIndex.put(Pair.create(mediaExtractor, Integer.valueOf(i2)), Integer.valueOf(iAddTrack));
                }
            } catch (IOException e) {
                Log.e("ScreenRecordingMuxer", "error creating extractor: " + str);
                e.printStackTrace();
                mediaExtractor.release();
            }
        }
        mediaMuxer.start();
        for (Pair pair : this.mExtractorIndexToMuxerIndex.keySet()) {
            MediaExtractor mediaExtractor2 = (MediaExtractor) pair.first;
            mediaExtractor2.selectTrack(((Integer) pair.second).intValue());
            int iIntValue = ((Integer) this.mExtractorIndexToMuxerIndex.get(pair)).intValue();
            Log.d("ScreenRecordingMuxer", "track format: " + mediaExtractor2.getTrackFormat(((Integer) pair.second).intValue()));
            mediaExtractor2.seekTo(0L, 2);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4194304);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                int sampleData = mediaExtractor2.readSampleData(byteBufferAllocate, byteBufferAllocate.arrayOffset());
                bufferInfo.size = sampleData;
                if (sampleData < 0) {
                    break;
                }
                bufferInfo.presentationTimeUs = mediaExtractor2.getSampleTime();
                bufferInfo.flags = mediaExtractor2.getSampleFlags();
                mediaMuxer.writeSampleData(iIntValue, byteBufferAllocate, bufferInfo);
                mediaExtractor2.advance();
            }
        }
        ArrayList arrayList = this.mExtractors;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((MediaExtractor) obj).release();
        }
        mediaMuxer.stop();
        mediaMuxer.release();
    }
}
