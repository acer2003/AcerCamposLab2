package ph.edu.comteq.acercamposlab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import ph.edu.comteq.acercamposlab2.ui.theme.AcerCamposLab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AcerCamposLab2Theme {
                Scaffold { innerPadding ->
                    BusinessCardApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) {
    var isPressed by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = "Profile picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        //My Information
        Text(
            text = "Acer P. Campos",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Android Developer Student",
            fontSize = 16.sp,
            color = Color.Gray
        )

        // Ito yung ginagamit para sa mga spacing
        Spacer(modifier = Modifier.height(24.dp))

        ContactInfo(
            icon = Icons.Default.Email,
            info = "camposacer2@gmail.com"
        )

        // Ito yung ginagamit para sa mga spacing
        Spacer(modifier = Modifier.height(8.dp))

        ContactInfo(
            icon = Icons.Default.Phone,
            info = "09195467919"
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { isPressed = !isPressed },
            //Magbabago kulay ng button pag pinindot
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White
            )
        ) {
            Text(
                //Magbabago text ng button pag pinindot
                text = if (isPressed) "Thanks for connecting!" else "Connect with me"
            )
        }
    }
}

@Composable
fun ContactInfo(icon: androidx.compose.ui.graphics.vector.ImageVector, info: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.Blue
        )

        // Ito yung ginagamit para sa mga spacing
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = info)
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    AcerCamposLab2Theme {
        BusinessCardApp()
    }
}
