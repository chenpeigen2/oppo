package com.android.systemui.screenrecord;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.util.MathUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenInternalAudioRecorder$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ScreenInternalAudioRecorder f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() throws MediaCodec.CryptoException {
        short[] sArr;
        short[] sArr2;
        int i;
        int i2;
        int i3;
        ScreenInternalAudioRecorder screenInternalAudioRecorder = this.f$0;
        int i4 = this.f$1;
        byte[] bArr = new byte[i4];
        boolean z = screenInternalAudioRecorder.mMic;
        if (z) {
            int i5 = i4 / 2;
            sArr = new short[i5];
            sArr2 = new short[i5];
        } else {
            sArr = null;
            sArr2 = null;
        }
        short s = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (!screenInternalAudioRecorder.mStarted) {
                break;
            }
            AudioRecord audioRecord = screenInternalAudioRecorder.mAudioRecord;
            if (z) {
                int i10 = audioRecord.read(sArr, i6, sArr.length - i6);
                int i11 = screenInternalAudioRecorder.mAudioRecordMic.read(sArr2, i7, sArr2.length - i7);
                if (i10 < 0 && i11 < 0) {
                    break;
                }
                if (i10 < 0) {
                    Arrays.fill(sArr, s);
                    i6 = i7;
                    i10 = i11;
                }
                if (i11 < 0) {
                    Arrays.fill(sArr2, s);
                    i7 = i6;
                    i11 = i10;
                }
                i8 = i10 + i6;
                i9 = i11 + i7;
                int iMin = Math.min(i8, i9);
                i = iMin * 2;
                int i12 = s;
                while (true) {
                    i3 = 32767;
                    if (i12 >= iMin) {
                        break;
                    }
                    sArr2[i12] = (short) MathUtils.constrain((int) (sArr2[i12] * 1.4f), -32768, 32767);
                    i12++;
                }
                int i13 = 0;
                while (i13 < iMin) {
                    short sConstrain = (short) MathUtils.constrain(sArr[i13] + sArr2[i13], -32768, i3);
                    int i14 = i13 * 2;
                    bArr[i14] = (byte) (sConstrain & 255);
                    bArr[i14 + 1] = (byte) ((sConstrain >> 8) & 255);
                    i13++;
                    i3 = 32767;
                }
                for (int i15 = 0; i15 < i6 - iMin; i15++) {
                    sArr[i15] = sArr[iMin + i15];
                }
                for (int i16 = 0; i16 < i7 - iMin; i16++) {
                    sArr2[i16] = sArr2[iMin + i16];
                }
                i6 = i8 - iMin;
                i7 = i9 - iMin;
                s = 0;
            } else {
                i = audioRecord.read(bArr, (int) s, i4);
            }
            if (i < 0) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(i9, "ScreenAudioRecorder", FloatList$$ExternalSyntheticOutline0.m("read error ", i, i8, ", shorts internal: ", ", shorts mic: "));
                break;
            }
            int i17 = s;
            while (true) {
                if (i <= 0) {
                    i2 = i6;
                    break;
                }
                i2 = i6;
                int iDequeueInputBuffer = screenInternalAudioRecorder.mCodec.dequeueInputBuffer(500L);
                if (iDequeueInputBuffer < 0) {
                    screenInternalAudioRecorder.writeOutput();
                    break;
                }
                ByteBuffer inputBuffer = screenInternalAudioRecorder.mCodec.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                int iCapacity = inputBuffer.capacity();
                if (i <= iCapacity) {
                    iCapacity = i;
                }
                i -= iCapacity;
                inputBuffer.put(bArr, i17, iCapacity);
                i17 += iCapacity;
                byte[] bArr2 = bArr;
                screenInternalAudioRecorder.mCodec.queueInputBuffer(iDequeueInputBuffer, 0, iCapacity, screenInternalAudioRecorder.mPresentationTime, 0);
                long j = screenInternalAudioRecorder.mTotalBytes + iCapacity;
                screenInternalAudioRecorder.mTotalBytes = j;
                screenInternalAudioRecorder.mConfig.getClass();
                screenInternalAudioRecorder.mPresentationTime = ((j / 2) * 1000000) / 44100;
                screenInternalAudioRecorder.writeOutput();
                i6 = i2;
                bArr = bArr2;
                z = z;
            }
            i6 = i2;
            bArr = bArr;
            z = z;
            s = 0;
        }
        screenInternalAudioRecorder.mCodec.queueInputBuffer(screenInternalAudioRecorder.mCodec.dequeueInputBuffer(500L), 0, 0, screenInternalAudioRecorder.mPresentationTime, 4);
        screenInternalAudioRecorder.writeOutput();
    }
}
