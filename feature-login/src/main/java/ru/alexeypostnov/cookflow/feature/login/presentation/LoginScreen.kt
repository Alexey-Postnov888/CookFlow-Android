package ru.alexeypostnov.cookflow.feature.login.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.alexeypostnov.cookflow.feature.login.R

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    val viewModel: LoginViewModel = koinViewModel()

    val username by viewModel.username.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loginSuccess.collect {
            onLoginSuccess()
        }
    }

    LoginScreenContent(
        onLoginSuccess = onLoginSuccess,
        username = username,
        password = password,
        onUsernameChanged = viewModel::updateUsername,
        onPasswordChanged = viewModel::updatePassword,
        onLoginClick = viewModel::login
    )
}

@Composable
fun LoginScreenContent(
    onLoginSuccess: () -> Unit,
    username: String,
    password: String,
    onUsernameChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onLoginClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val context = LocalContext.current

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .padding(16.dp)
    ) {
        val (title, usernameTextFieldLabel, usernameTextField, passwordTextFieldLabel, passwordTextField, loginButton) = createRefs()

        Text("Вход", style = MaterialTheme.typography.displaySmall, modifier = Modifier
            .constrainAs(title){
                top.linkTo(parent.top, margin = 35.dp)
                centerHorizontallyTo(parent)
            })

        Text(
            "Email",
            modifier = Modifier
                .constrainAs(usernameTextFieldLabel) {
                    top.linkTo(title.bottom, margin = 28.dp)
                    start.linkTo(parent.start)
                },
            fontSize = 16.sp,
//            color = White
        )

        TextField(
            value = username,
            onValueChange = onUsernameChanged,
            placeholder = {
                Text(
                    "ivanov1234",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 20.sp,
                    letterSpacing = 0.25.sp,
//                    color = OnLightGray
                )
            },
            shape = RoundedCornerShape(30.dp),
            colors = TextFieldDefaults.colors(
//                unfocusedContainerColor = LightGray,
//                focusedContainerColor = LightGray,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
            ),
            textStyle = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .constrainAs(usernameTextField) {
                    top.linkTo(usernameTextFieldLabel.bottom, margin = 8.dp)
                    centerHorizontallyTo(parent)
                },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        Text(
            "Пароль",
            modifier = Modifier
                .constrainAs(passwordTextFieldLabel) {
                    top.linkTo(usernameTextField.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                },
            fontSize = 16.sp,
//            color = White
        )

        var passwordVisible by remember { mutableStateOf(false) }

        TextField(
            value = password,
            onValueChange = onPasswordChanged,
            placeholder = {
                Text(
                    "Введите пароль",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 20.sp,
                    letterSpacing = 0.25.sp,
//                    color = OnLightGray
                )
            },
            shape = RoundedCornerShape(30.dp),
            colors = TextFieldDefaults.colors(
//                unfocusedContainerColor = LightGray,
//                focusedContainerColor = LightGray,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
            ),
            textStyle = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .constrainAs(passwordTextField) {
                    top.linkTo(passwordTextFieldLabel.bottom, margin = 8.dp)
                    centerHorizontallyTo(parent)
                },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector =
                            if (passwordVisible)
                                ImageVector.vectorResource(R.drawable.visibility_24)
                            else
                                ImageVector.vectorResource(R.drawable.visibility_off_24),
                        contentDescription =
                            if (passwordVisible)
                                "Показать пароль"
                            else
                                "Скрыть пароль",
//                        tint = OnLightGray
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .constrainAs(loginButton) {
                    top.linkTo(passwordTextField.bottom, margin = 24.dp)
                    start.linkTo(parent.start)
                },
            onClick = { onLoginClick() },
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
//                containerColor = Green,
//                disabledContainerColor = DarkGray
            ),
            contentPadding = PaddingValues(vertical = 10.dp),
//            enabled = isValid
        ) {
            Text(
                text = "Вход",
                style = MaterialTheme.typography.labelLarge,
//                color = White,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
@Preview
fun LoginScreenPreview() {
    LoginScreenContent(
        onLoginSuccess = { },
        username = "",
        password = "",
        onUsernameChanged = {  },
        onPasswordChanged = {  }
    ) { }
}