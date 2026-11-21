package com.application.material.bookmarkswallet.app.features.settings.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.application.material.bookmarkswallet.app.features.bookmarkList.model.User
import com.application.material.bookmarkswallet.app.features.hp.viewmodel.SharingStartedWhileSubscr
import com.application.material.bookmarkswallet.app.features.hp.viewmodel.UserState
import com.application.material.bookmarkswallet.app.features.login.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(application: Application,
    authRepository: AuthRepository) :
    AndroidViewModel(application = application) {

    val userState: StateFlow<UserState> =
        authRepository.userFlow
            .map {
                when {
                    it == null -> UserState(
                        state = UserState.Init()
                    )

                    else -> UserState(
                        state = UserState.LoggedIn(
                            user = it
                        )
                    )
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStartedWhileSubscr(),
                initialValue = UserState()
            )
//    fun signIn(email: String, password: String) {
//        auth = FirebaseAuth.getInstance()
//        auth.signInWithEmailAndPassword(email, password)
//    }
//
//    fun signOut() {
//        auth = FirebaseAuth.getInstance()
//        auth.signOut()
//    }

}