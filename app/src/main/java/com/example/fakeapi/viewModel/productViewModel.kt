package com.example.fakeapi.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fakeapi.model.Product
import com.example.fakeapi.networking.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class Result<out T> {
    object Loading : Result<Nothing>()
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
}

class ProductViewModel : ViewModel() {

    private val _products = MutableStateFlow<Result<List<Product>>>(Result.Loading)
    val products: StateFlow<Result<List<Product>>> = _products

    init {
        fetchProducts()
    }
//this is for gives the result of connection and fetching
    private fun fetchProducts() {
        viewModelScope.launch {
            _products.value = Result.Loading
            //this is for connections problem
            try {
                val result = RetrofitClient.apiService.getProduct()
                _products.value = Result.Success(result)
            } catch (e: Exception) {
                _products.value = Result.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
