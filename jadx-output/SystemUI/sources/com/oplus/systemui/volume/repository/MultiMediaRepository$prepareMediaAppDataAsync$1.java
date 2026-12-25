package com.oplus.systemui.volume.repository;

import android.content.res.Resources;
import android.media.AudioPlaybackConfiguration;
import android.provider.Settings;
import com.android.systemui.R;
import com.oplus.systemui.volume.repository.MultiMediaRepository;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.volume.utils.MultiMediaVolumeUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiMediaRepository$prepareMediaAppDataAsync$1 implements Runnable {
    public /* synthetic */ MultiMediaRepository$$ExternalSyntheticLambda3 $callback;
    public /* synthetic */ List $pidsToAdd;
    public /* synthetic */ HashMap $sampleConfigByPid;
    public /* synthetic */ MultiMediaRepository this$0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int clientUid;
        String packageName;
        String mediaAppName;
        String label;
        ArrayList arrayList = new ArrayList();
        String[] stringArray = this.this$0.getContext().getResources().getStringArray(R.array.multi_media_app_blacklist);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = this.$pidsToAdd.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AudioPlaybackConfiguration audioPlaybackConfiguration = (AudioPlaybackConfiguration) this.$sampleConfigByPid.get(Integer.valueOf(iIntValue));
            if (audioPlaybackConfiguration != null && (clientUid = audioPlaybackConfiguration.getClientUid()) != -1) {
                MultiMediaRepository.AppInfoCacheEntry appInfoCacheEntry = (MultiMediaRepository.AppInfoCacheEntry) this.this$0.pidToAppInfoCache.get(Integer.valueOf(iIntValue));
                if (appInfoCacheEntry == null || appInfoCacheEntry.getUid() != clientUid || jCurrentTimeMillis - appInfoCacheEntry.getCachedAt() >= 30000) {
                    packageName = MultiMediaVolumeUtil.getPackageName(this.this$0.getContext(), iIntValue);
                    if (packageName != null && !ArraysKt___ArraysKt.contains(stringArray, packageName) && (mediaAppName = MultiMediaVolumeUtil.getMediaAppName(this.this$0.getContext(), packageName)) != null) {
                        this.this$0.pidToAppInfoCache.put(Integer.valueOf(iIntValue), new MultiMediaRepository.AppInfoCacheEntry(packageName, mediaAppName, clientUid, jCurrentTimeMillis));
                        label = mediaAppName;
                    }
                } else {
                    packageName = appInfoCacheEntry.getPkg();
                    label = appInfoCacheEntry.getLabel();
                }
                String str = packageName;
                arrayList.add(new MultiMediaRepository.MediaAppInfo(iIntValue, str, label, clientUid, audioPlaybackConfiguration.getPlayerInterfaceId(), (int) (Settings.Global.getFloat(this.this$0.getContext().getContentResolver(), str + MultiMediaRepository.MULTI_MEDIA_PACKAGE_SUFFIX, -1.0f) * 100.0f)));
            }
        }
        MultiMediaRepository.access$pruneExpiredCache(this.this$0, jCurrentTimeMillis);
        MultiMediaRepository$$ExternalSyntheticLambda3 multiMediaRepository$$ExternalSyntheticLambda3 = this.$callback;
        MultiMediaRepository.RunnableC23001 runnableC23001 = new MultiMediaRepository.RunnableC23001(1);
        runnableC23001.this$0 = multiMediaRepository$$ExternalSyntheticLambda3;
        runnableC23001.$onComplete = arrayList;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC23001);
    }
}
