package com.example.ujian1pemrogramanandroidadvance.data.ui.insert

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ujian1pemrogramanandroidadvance.data.response.DetailEventResponse
import com.example.ujian1pemrogramanandroidadvance.data.response.EventItem
import com.example.ujian1pemrogramanandroidadvance.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailViewModel : ViewModel() {

    private val _event = MutableLiveData<EventItem>()
    val event: LiveData<EventItem> = _event

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun getDetailEvent(id: Int) {
        _isLoading.value = true

        ApiConfig.getApiService().getDetailEvent(id)
            .enqueue(object : Callback<DetailEventResponse> {

                override fun onResponse(
                    call: Call<DetailEventResponse>,
                    response: Response<DetailEventResponse>
                ) {
                    _isLoading.value = false
                    if (response.isSuccessful) {
                        _event.value = response.body()?.event
                    }
                }

                override fun onFailure(call: Call<DetailEventResponse>, t: Throwable) {
                    _isLoading.value = false
                }
            })
    }
}